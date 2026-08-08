package com.campusconnect.app.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.campusconnect.app.model.Timetable
import com.campusconnect.app.repository.TimetableRepository

class TimetableViewModel : ViewModel() {

    private val repository = TimetableRepository()

    val timetables = mutableStateListOf<Timetable>()


    fun loadTimetable(

        branch: String,

        semester: String,

        onSuccess: (Timetable?) -> Unit,

        onFailure: (String) -> Unit

    ) {

        repository.getTimetable(

            branch = branch,

            semester = semester,

            onSuccess = onSuccess,

            onFailure = onFailure

        )

    }

    fun uploadTimetable(

        pdfUri: android.net.Uri,

        branch: String,

        semester: String,

        onSuccess: () -> Unit,

        onFailure: (String) -> Unit

    ) {

        repository.uploadTimetable(

            pdfUri = pdfUri,

            branch = branch,

            semester = semester,

            onSuccess = onSuccess,

            onFailure = onFailure

        )

    }

}