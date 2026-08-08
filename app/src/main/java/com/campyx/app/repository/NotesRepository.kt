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


    fun getNotes(

        branch: String,

        semester: String,

        onSuccess: (List<Note>) -> Unit,

        onFailure: (String) -> Unit

    ) {

        db.collection("notes")

            .whereEqualTo("branch", branch)

            .whereEqualTo("semester", semester)

            .get()

            .addOnSuccessListener { result ->

                val notes = result.toObjects(Note::class.java)

                onSuccess(notes)

            }

            .addOnFailureListener {

                onFailure(it.message ?: "Unable to load notes")

            }

    }


    fun getNotesBySubject(

        branch: String,

        semester: String,

        subject: String,

        onSuccess: (List<Note>) -> Unit,

        onFailure: (String) -> Unit

    ) {

        db.collection("notes")

            .whereEqualTo("branch", branch)

            .whereEqualTo("semester", semester)

            .whereEqualTo("subject", subject)

            .get()

            .addOnSuccessListener {

                android.util.Log.d(
                    "NOTES_DEBUG",
                    "Found ${it.size()} notes"
                )

                onSuccess(it.toObjects(Note::class.java))

            }

            .addOnFailureListener {

                onFailure(it.message ?: "Unable to load notes")

            }

    }


    fun deleteNote(

        note: Note,

        onSuccess: () -> Unit,

        onFailure: (String) -> Unit

    ) {

        db.collection("notes")
            .document(note.id)
            .delete()
            .addOnSuccessListener {



                storage
                    .getReferenceFromUrl(note.pdfUrl)
                    .delete()
                    .addOnSuccessListener {

                        onSuccess()

                    }
                    .addOnFailureListener {

                        onFailure(
                            it.message ?: "Unable to delete PDF"
                        )

                    }

            }
            .addOnFailureListener {

                onFailure(
                    it.message ?: "Unable to delete note"
                )

            }

    }


    fun updateNote(

        note: Note,

        onSuccess: () -> Unit,

        onFailure: (String) -> Unit

    ) {

        db.collection("notes")
            .document(note.id)
            .set(note)
            .addOnSuccessListener {

                onSuccess()

            }
            .addOnFailureListener {

                onFailure(
                    it.message ?: "Unable to update note"
                )

            }

    }
    fun uploadNote(

        pdfUri: Uri,

        title: String,

        subject: String,

        branch: String,

        semester: String,

        description: String,

        onSuccess: () -> Unit,

        onFailure: (String) -> Unit

    )


    {

        val noteId = UUID.randomUUID().toString()

        val storageRef = storage.reference
            .child("notes/$branch/$semester/$noteId.pdf")

        storageRef.putFile(pdfUri)

            .addOnSuccessListener {

                storageRef.downloadUrl

                    .addOnSuccessListener { downloadUrl ->

                        val note = Note(

                            id = noteId,

                            title = title,

                            subject = subject,

                            branch = branch,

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