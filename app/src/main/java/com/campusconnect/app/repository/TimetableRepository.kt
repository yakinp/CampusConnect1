package com.campusconnect.app.repository

import android.net.Uri
import com.campusconnect.app.model.Timetable
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import java.util.UUID

class TimetableRepository {

    private val db = FirebaseFirestore.getInstance()

    private val storage = FirebaseStorage.getInstance()

    private val auth = FirebaseAuth.getInstance()


    fun getTimetable(

        branch: String,

        semester: String,

        onSuccess: (Timetable?) -> Unit,

        onFailure: (String) -> Unit

    ) {

        val timetableId = "${branch}_${semester}"

        db.collection("timetables")
            .document(timetableId)
            .get()
            .addOnSuccessListener {

                if (it.exists()) {

                    onSuccess(it.toObject(Timetable::class.java))

                } else {

                    onSuccess(null)

                }

            }
            .addOnFailureListener {

                onFailure(it.message ?: "Unable to load timetable")

            }

    }

    fun uploadTimetable(

        pdfUri: Uri,

        branch: String,

        semester: String,

        onSuccess: () -> Unit,

        onFailure: (String) -> Unit

    ) {

        val timetableId = "${branch}_${semester}"

        val storageRef = storage.reference
            .child("timetables/$branch/$semester/timetable.pdf")

        storageRef.putFile(pdfUri)

            .addOnSuccessListener {

                storageRef.downloadUrl

                    .addOnSuccessListener { downloadUrl ->

                        val timetable = Timetable(

                            id = timetableId,

                            branch = branch,

                            semester = semester,

                            pdfUrl = downloadUrl.toString(),

                            fileName = "Timetable.pdf",

                            uploadedBy = auth.currentUser?.uid ?: "",

                            uploadedAt = System.currentTimeMillis()

                        )

                        db.collection("timetables")

                            .document(timetableId)

                            .set(timetable)

                            .addOnSuccessListener {

                                onSuccess()

                            }

                            .addOnFailureListener {

                                onFailure(
                                    it.message ?: "Firestore Error"
                                )

                            }

                    }

                    .addOnFailureListener {

                        onFailure(
                            it.message ?: "Download URL Error"
                        )

                    }

            }

            .addOnFailureListener {

                onFailure(
                    it.message ?: "Storage Upload Error"
                )

            }

    }

}