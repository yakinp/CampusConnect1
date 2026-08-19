package com.campyx.app.repository

import com.campyx.app.model.Chat
import com.google.firebase.firestore.FirebaseFirestore

class ChatRepository {

    private val db = FirebaseFirestore.getInstance()


    fun getChats(
        userUid: String,
        onSuccess: (List<Chat>) -> Unit,
        onFailure: (String) -> Unit
    ) {

        val chatsRef = db.collection("chats")

        chatsRef
            .whereEqualTo("buyerUid", userUid)
            .get()
            .addOnSuccessListener { buyerSnapshot ->

                chatsRef
                    .whereEqualTo("sellerUid", userUid)
                    .get()
                    .addOnSuccessListener { sellerSnapshot ->

                        val chats = (
                                buyerSnapshot.toObjects(Chat::class.java) +
                                        sellerSnapshot.toObjects(Chat::class.java)
                                )
                            .distinctBy { it.chatId }
                            .sortedByDescending { it.lastMessageTime }

                        android.util.Log.d(
                            "CHAT_DEBUG",
                            "Chats loaded successfully: ${chats.size}"
                        )

                        onSuccess(chats)

                    }
                    .addOnFailureListener {

                        onFailure(
                            it.message ?: "Failed to load seller chats"
                        )

                    }

            }
            .addOnFailureListener {

                onFailure(
                    it.message ?: "Failed to load buyer chats"
                )

            }
    }

    fun createOrOpenChat(

        buyerUid: String,

        sellerUid: String,

        productId: String,

        productTitle: String,

        productImage: String,

        onSuccess: (String) -> Unit,

        onFailure: (String) -> Unit

    ) {

        db.collection("chats")

            .whereEqualTo("buyerUid", buyerUid)

            .whereEqualTo("sellerUid", sellerUid)

            .whereEqualTo("productId", productId)

            .get()

            .addOnSuccessListener { documents ->

                if (!documents.isEmpty) {

                    onSuccess(documents.documents.first().id)

                } else {

                    val chatId = db.collection("chats").document().id

                    val chat = Chat(

                        chatId = chatId,

                        buyerUid = buyerUid,

                        sellerUid = sellerUid,

                        productId = productId,

                        productTitle = productTitle,

                        productImage = productImage,

                        lastMessage = "",

                        lastMessageTime = System.currentTimeMillis()

                    )

                    db.collection("chats")

                        .document(chatId)

                        .set(chat)

                        .addOnSuccessListener {

                            onSuccess(chatId)

                        }

                        .addOnFailureListener {

                            onFailure(it.message ?: "Failed")

                        }

                }

            }

            .addOnFailureListener {

                onFailure(it.message ?: "Failed")

            }

    }

    fun getInterestedBuyersCount(
        productId: String,
        onSuccess: (Int) -> Unit,
        onFailure: (String) -> Unit
    ) {

        db.collection("chats")
            .whereEqualTo("productId", productId)
            .get()
            .addOnSuccessListener { documents ->

                val uniqueBuyers = documents.documents
                    .mapNotNull { it.getString("buyerUid") }
                    .toSet()

                onSuccess(uniqueBuyers.size)

            }
            .addOnFailureListener {

                onFailure(it.message ?: "Failed")

            }

    }
    fun deleteChat(
        chatId: String,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {

        db.collection("chats")
            .document(chatId)
            .collection("messages")
            .get()
            .addOnSuccessListener { snapshot ->

                val batch = db.batch()

                snapshot.documents.forEach { message ->
                    batch.delete(message.reference)
                }

                batch.commit()
                    .addOnSuccessListener {

                        db.collection("chats")
                            .document(chatId)
                            .delete()
                            .addOnSuccessListener {

                                onSuccess()

                            }
                            .addOnFailureListener {

                                onFailure(it.message ?: "Failed")

                            }

                    }
                    .addOnFailureListener {

                        onFailure(it.message ?: "Failed")

                    }

            }
            .addOnFailureListener {

                onFailure(it.message ?: "Failed")

            }

    }

}