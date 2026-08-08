package com.campusconnect.app.repository

import com.campusconnect.app.model.Message
import com.google.firebase.firestore.FirebaseFirestore

class MessageRepository {

    private val db = FirebaseFirestore.getInstance()

    fun sendMessage(

        chatId: String,

        message: Message,

        onSuccess: () -> Unit,

        onFailure: (String) -> Unit

    ) {

        db.collection("chats")
            .document(chatId)
            .collection("messages")
            .document(message.messageId)
            .set(message)
            .addOnSuccessListener {

                db.collection("chats")
                    .document(chatId)
                    .update(
                        mapOf(
                            "lastMessage" to message.message,
                            "lastMessageTime" to message.timestamp
                        )
                    )

                onSuccess()

            }
            .addOnFailureListener {

                onFailure(it.message ?: "Failed to send message")

            }

    }

    fun listenMessages(

        chatId: String,

        onSuccess: (List<Message>) -> Unit,

        onFailure: (String) -> Unit

    ) {

        db.collection("chats")
            .document(chatId)
            .collection("messages")
            .orderBy("timestamp")
            .addSnapshotListener { value, error ->

                if (error != null) {

                    onFailure(error.message ?: "Error")

                    return@addSnapshotListener

                }

                val messages =
                    value?.toObjects(Message::class.java)
                        ?: emptyList()

                onSuccess(messages)

            }

    }
    fun deleteMessage(
        chatId: String,
        messageId: String,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {

        db.collection("chats")
            .document(chatId)
            .collection("messages")
            .document(messageId)
            .delete()
            .addOnSuccessListener {

                onSuccess()

            }
            .addOnFailureListener {

                onFailure(it.message ?: "Failed to delete message")

            }

    }

}
