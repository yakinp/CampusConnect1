package com.campusconnect.app.viewmodel

import androidx.lifecycle.ViewModel
import com.campusconnect.app.model.Announcement
import com.campusconnect.app.repository.AnnouncementRepository

class AnnouncementViewModel : ViewModel() {

    private val repository = AnnouncementRepository()

    fun addAnnouncement(
        announcement: Announcement,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {
        repository.addAnnouncement(
            announcement,
            onSuccess,
            onFailure
        )
    }

    fun getAnnouncements(
        studentDepartment: String,
        studentSemester: String,
        onSuccess: (List<Announcement>) -> Unit,
        onFailure: (String) -> Unit
    ) {

        repository.getAnnouncements(
            studentDepartment = studentDepartment,
            studentSemester = studentSemester,
            onSuccess = onSuccess,
            onFailure = onFailure
        )

    }

    fun updateAnnouncement(
        announcement: Announcement,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {
        repository.updateAnnouncement(
            announcement,
            onSuccess,
            onFailure
        )
    }

    fun deleteAnnouncement(
        id: String,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {
        repository.deleteAnnouncement(
            id,
            onSuccess,
            onFailure
        )
    }

}