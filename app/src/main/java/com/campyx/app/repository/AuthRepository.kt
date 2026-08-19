package com.campyx.app.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage

class AuthRepository {

    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()

    private val storage = FirebaseStorage.getInstance()

    fun login(
        email: String,
        password: String,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {

        auth.signInWithEmailAndPassword(email, password)
            .addOnSuccessListener {

                val user = auth.currentUser

                if (user != null && user.isEmailVerified) {

                    onSuccess()

                } else {

                    auth.signOut()

                    onFailure("Please verify your email before logging in.")

                }

            }
            .addOnFailureListener {

                onFailure(it.message ?: "Login Failed")

            }

    }

    fun register(
        email: String,
        password: String,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {

        auth.createUserWithEmailAndPassword(email, password)
            .addOnSuccessListener {

                auth.currentUser?.sendEmailVerification()

                onSuccess()

            }
            .addOnFailureListener {

                onFailure(it.message ?: "Registration Failed")

            }

    }

    fun getStudentDetails(
        uid: String,
        onSuccess: (String, String) -> Unit,
        onFailure: (String) -> Unit
    ) {

        db.collection("users")
            .document(uid)
            .get()
            .addOnSuccessListener {

                val department = it.getString("department") ?: ""
                val semester = it.getString("semester") ?: ""

                onSuccess(department, semester)

            }
            .addOnFailureListener {

                onFailure(it.message ?: "Unable to load student details")

            }

    }

    fun getUserRole(
        uid: String,
        onResult: (String?) -> Unit
    ) {

        db.collection("users")
            .document(uid)
            .get()
            .addOnSuccessListener {

                onResult(it.getString("role"))

            }
            .addOnFailureListener {

                onResult(null)

            }

    }

    fun forgotPassword(
        email: String,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {

        auth.sendPasswordResetEmail(email)
            .addOnSuccessListener {

                onSuccess()

            }
            .addOnFailureListener {

                onFailure(it.message ?: "Unable to send email")

            }

    }

    fun logout() {

        auth.signOut()

    }

    fun getCurrentUser() = auth.currentUser

    fun getCurrentUserDetails(
        onSuccess: (String, String, String) -> Unit,
        onFailure: (String) -> Unit
    ) {

        val uid = auth.currentUser?.uid

        if (uid == null) {
            onFailure("User not logged in")
            return
        }

        db.collection("users")
            .document(uid)
            .get()
            .addOnSuccessListener {

                val branch = it.getString("department") ?: ""

                val semester = it.getString("semester") ?: ""

                val role = it.getString("role") ?: ""

                onSuccess(branch, semester, role)

            }
            .addOnFailureListener {

                onFailure(it.message ?: "Unable to load user")

            }
    }

    fun deleteAccount(
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {

        val user = auth.currentUser

        if (user == null) {
            onFailure("User not logged in")
            return
        }

        val uid = user.uid

        // 1. Find all marketplace products owned by this user
        db.collection("marketplace")
            .whereEqualTo("sellerUid", uid)
            .get()
            .addOnSuccessListener { productsSnapshot ->

                val products = productsSnapshot.documents

                // Delete product images from Firebase Storage
                val imageDeletionTasks = mutableListOf<com.google.android.gms.tasks.Task<Void>>()

                products.forEach { product ->

                    val imageUrls =
                        product.get("imageUrls") as? List<*>
                            ?: emptyList<Any>()

                    imageUrls.forEach { url ->

                        if (url is String && url.isNotBlank()) {

                            try {

                                imageDeletionTasks.add(
                                    storage
                                        .getReferenceFromUrl(url)
                                        .delete()
                                )

                            } catch (_: Exception) {
                                // Ignore invalid/old image URLs
                            }

                        }

                    }
                }

                com.google.android.gms.tasks.Tasks
                    .whenAllComplete(imageDeletionTasks)
                    .addOnCompleteListener {

                        // 2. Delete marketplace products + viewers
                        deleteMarketplaceProducts(
                            products,
                            onSuccess = {

                                // 3. Find all chats involving this user
                                deleteUserChats(
                                    uid = uid,
                                    onSuccess = {

                                        // 4. Delete user document
                                        db.collection("users")
                                            .document(uid)
                                            .delete()
                                            .addOnSuccessListener {

                                                // 5. Delete Firebase Authentication account LAST
                                                user.delete()
                                                    .addOnSuccessListener {

                                                        auth.signOut()

                                                        onSuccess()

                                                    }
                                                    .addOnFailureListener {

                                                        onFailure(
                                                            it.message
                                                                ?: "Failed to delete authentication account"
                                                        )

                                                    }

                                            }
                                            .addOnFailureListener {

                                                onFailure(
                                                    it.message
                                                        ?: "Failed to delete user data"
                                                )

                                            }

                                    },
                                    onFailure = onFailure
                                )

                            },
                            onFailure = onFailure
                        )
                    }

            }
            .addOnFailureListener {

                onFailure(
                    it.message
                        ?: "Failed to find marketplace products"
                )

            }
    }
        private fun deleteMarketplaceProducts(
            products: List<com.google.firebase.firestore.DocumentSnapshot>,
            onSuccess: () -> Unit,
            onFailure: (String) -> Unit
        ) {

            if (products.isEmpty()) {
                onSuccess()
                return
            }

            val remaining = products.size
            var completed = 0
            var failed = false

            products.forEach { product ->

                product.reference
                    .collection("viewers")
                    .get()
                    .addOnSuccessListener { viewers ->

                        val batch = db.batch()

                        viewers.documents.forEach { viewer ->
                            batch.delete(viewer.reference)
                        }

                        batch.delete(product.reference)

                        batch.commit()
                            .addOnSuccessListener {

                                if (failed) return@addOnSuccessListener

                                completed++

                                if (completed == remaining) {
                                    onSuccess()
                                }

                            }
                            .addOnFailureListener {

                                if (failed) return@addOnFailureListener

                                failed = true

                                onFailure(
                                    it.message
                                        ?: "Failed to delete marketplace data"
                                )

                            }

                    }
                    .addOnFailureListener {

                        if (failed) return@addOnFailureListener

                        failed = true

                        onFailure(
                            it.message
                                ?: "Failed to delete marketplace viewers"
                        )

                    }
            }
        }
            private fun deleteUserChats(
                uid: String,
                onSuccess: () -> Unit,
                onFailure: (String) -> Unit
            ) {

                db.collection("chats")
                    .whereEqualTo("buyerUid", uid)
                    .get()
                    .addOnSuccessListener { buyerChats ->

                        db.collection("chats")
                            .whereEqualTo("sellerUid", uid)
                            .get()
                            .addOnSuccessListener { sellerChats ->

                                val chats =
                                    (buyerChats.documents + sellerChats.documents)
                                        .distinctBy { it.id }

                                if (chats.isEmpty()) {
                                    onSuccess()
                                    return@addOnSuccessListener
                                }

                                var completed = 0
                                var failed = false

                                chats.forEach { chat ->

                                    chat.reference
                                        .collection("messages")
                                        .get()
                                        .addOnSuccessListener { messages ->

                                            val batch = db.batch()

                                            messages.documents.forEach { message ->
                                                batch.delete(message.reference)
                                            }

                                            batch.delete(chat.reference)

                                            batch.commit()
                                                .addOnSuccessListener {

                                                    if (failed) return@addOnSuccessListener

                                                    completed++

                                                    if (completed == chats.size) {
                                                        onSuccess()
                                                    }

                                                }
                                                .addOnFailureListener {

                                                    if (failed) return@addOnFailureListener

                                                    failed = true

                                                    onFailure(
                                                        it.message
                                                            ?: "Failed to delete chats"
                                                    )

                                                }

                                        }
                                        .addOnFailureListener {

                                            if (failed) return@addOnFailureListener

                                            failed = true

                                            onFailure(
                                                it.message
                                                    ?: "Failed to delete messages"
                                            )

                                        }
                                }

                            }
                            .addOnFailureListener {

                                onFailure(
                                    it.message
                                        ?: "Failed to find seller chats"
                                )

                            }

                    }
                    .addOnFailureListener {

                        onFailure(
                            it.message
                                ?: "Failed to find buyer chats"
                        )

                    }
            }

        }