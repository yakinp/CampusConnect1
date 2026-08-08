package com.campusconnect.app.repository

import com.campusconnect.app.model.CampusNews
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import java.util.UUID

class CampusNewsRepository {

    private val db = FirebaseFirestore.getInstance()

    fun addNews(
        news: CampusNews,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {

        val id = UUID.randomUUID().toString()

        db.collection("campus_news")
            .document(id)
            .set(news.copy(id = id))
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener {
                onFailure(it.message ?: "Failed to publish news")
            }

    }

    fun getNews(
        onSuccess: (List<CampusNews>) -> Unit,
        onFailure: (String) -> Unit
    ) {

        db.collection("campus_news")
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .get()
            .addOnSuccessListener {

                onSuccess(it.toObjects(CampusNews::class.java))

            }
            .addOnFailureListener {

                onFailure(it.message ?: "Failed to load news")

            }

    }

    fun updateNews(
        news: CampusNews,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {

        db.collection("campus_news")
            .document(news.id)
            .set(news)
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener {
                onFailure(it.message ?: "Update failed")
            }

    }

    fun deleteNews(
        id: String,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {

        db.collection("campus_news")
            .document(id)
            .delete()
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener {
                onFailure(it.message ?: "Delete failed")
            }

    }

}