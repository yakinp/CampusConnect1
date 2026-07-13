package com.campusconnect.app.repository

import android.net.Uri
import com.campusconnect.app.model.Note
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import java.util.UUID

class NotesRepository {

    private val db = FirebaseFirestore.getInstance()

    private val storage = FirebaseStorage.getInstance()

    private val auth = FirebaseAuth.getInstance()


    fun uploadNote(

        pdfUri: Uri,

        title: String,

        subject: String,

        department: String,

        semester: String,

        description: String,

        onSuccess: () -> Unit,

        onFailure: (String) -> Unit

    ) {

        val noteId = UUID.randomUUID().toString()

        val storageRef = storage.reference
            .child("notes/$department/$semester/$noteId.pdf")

        storageRef.putFile(pdfUri)

            .addOnSuccessListener {

                storageRef.downloadUrl

                    .addOnSuccessListener { downloadUrl ->

                        val note = Note(

                            id = noteId,

                            title = title,

                            subject = subject,

                            department = department,

                            semester = semester,

                            description = description,

                            pdfUrl = downloadUrl.toString(),

                            uploadedBy = auth.currentUser?.uid ?: "",

                            uploadedAt = System.currentTimeMillis()

                        )

                        db.collection("notes")

                            .document(noteId)

                            .set(note)

                            .addOnSuccessListener {

                                onSuccess()

                            }

                            .addOnFailureListener {

                                onFailure(it.message ?: "Firestore Error")

                            }

                    }

                    .addOnFailureListener {

                        onFailure(it.message ?: "Download URL Error")

                    }

            }

            .addOnFailureListener {

                onFailure(it.message ?: "Storage Upload Error")

            }

    }
}