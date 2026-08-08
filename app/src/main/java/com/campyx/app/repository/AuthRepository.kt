package com.campusconnect.app.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class AuthRepository {

    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()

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

}