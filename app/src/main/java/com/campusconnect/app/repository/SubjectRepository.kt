package com.campusconnect.app.repository

import com.campusconnect.app.model.Subject
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import java.util.UUID

class SubjectsRepository {

    private val db = FirebaseFirestore.getInstance()

    private val auth = FirebaseAuth.getInstance()

    fun addSubject(

        subjectName: String,

        branch: String,

        semester: String,

        onSuccess: () -> Unit,

        onFailure: (String) -> Unit

    ) {

        val id = UUID.randomUUID().toString()

        val subject = Subject(

            id = id,

            subjectName = subjectName,

            branch = branch,

            semester = semester,

            createdBy = auth.currentUser?.uid ?: ""

        )

        db.collection("subjects")
            .document(id)
            .set(subject)
            .addOnSuccessListener {

                onSuccess()

            }
            .addOnFailureListener {

                onFailure(it.message ?: "Unable to create subject")

            }

    }

    fun deleteSubject(

        subject: Subject,

        onSuccess: () -> Unit,

        onFailure: (String) -> Unit

    ) {

        db.collection("notes")

            .whereEqualTo("branch", subject.branch)

            .whereEqualTo("semester", subject.semester)

            .whereEqualTo("subject", subject.subjectName)

            .get()

            .addOnSuccessListener { notes ->

                if (!notes.isEmpty) {

                    onFailure("Delete all notes in this subject first.")

                    return@addOnSuccessListener

                }

                db.collection("subjects")

                    .document(subject.id)

                    .delete()

                    .addOnSuccessListener {

                        onSuccess()

                    }

                    .addOnFailureListener {

                        onFailure(
                            it.message ?: "Unable to delete subject"
                        )

                    }

            }

            .addOnFailureListener {

                onFailure(
                    it.message ?: "Unable to check subject"
                )

            }

    }

    fun getSubjects(

        branch: String,

        semester: String,

        onSuccess: (List<Subject>) -> Unit,

        onFailure: (String) -> Unit

    ) {

        db.collection("subjects")
            .whereEqualTo("branch", branch)
            .whereEqualTo("semester", semester)
            .get()
            .addOnSuccessListener {

                onSuccess(it.toObjects(Subject::class.java))

            }
            .addOnFailureListener {

                onFailure(it.message ?: "Unable to load subjects")

            }

    }

}