package com.campusconnect.app.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.campusconnect.app.model.Announcement
import java.util.UUID

class AnnouncementRepository {

    private val db = FirebaseFirestore.getInstance()

    fun addAnnouncement(
        announcement: Announcement,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {

        val id = UUID.randomUUID().toString()

        db.collection("announcements")
            .document(id)
            .set(announcement.copy(id = id))
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener {
                onFailure(it.message ?: "Failed to add announcement")
            }
    }

    fun getAnnouncements(
        studentDepartment: String,
        studentSemester: String,
        onSuccess: (List<Announcement>) -> Unit,
        onFailure: (String) -> Unit
    ) {

        db.collection("announcements")
            .orderBy("pinned", com.google.firebase.firestore.Query.Direction.DESCENDING)
            .orderBy("createdAt", com.google.firebase.firestore.Query.Direction.DESCENDING)
            .get()
            .addOnSuccessListener {

                val list = it.toObjects(Announcement::class.java)
                val filtered = list.filter { announcement ->

                    (announcement.department.equals(studentDepartment, ignoreCase = true)
                            || announcement.department.equals("ALL", ignoreCase = true))

                            &&

                            (announcement.semester.equals(studentSemester, ignoreCase = true)
                                    || announcement.semester.equals("ALL", ignoreCase = true))

                }

                onSuccess(filtered)


            }
            .addOnFailureListener {

                onFailure(it.message ?: "Failed to load announcements")

            }

    }

    fun updateAnnouncement(
        announcement: Announcement,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {

        db.collection("announcements")
            .document(announcement.id)
            .set(announcement)
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener {
                onFailure(it.message ?: "Update failed")
            }

    }

    fun deleteAnnouncement(
        id: String,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {

        db.collection("announcements")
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