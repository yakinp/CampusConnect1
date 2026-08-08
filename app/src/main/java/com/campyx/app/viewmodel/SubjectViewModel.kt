package com.campyx.app.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.campyx.app.model.Subject
import com.campyx.app.repository.SubjectsRepository

class SubjectsViewModel : ViewModel() {

    private val repository = SubjectsRepository()

    val subjects = mutableStateListOf<Subject>()

    fun addSubject(
        subjectName: String,
        branch: String,
        semester: String,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {
        if (subjectName.isBlank()) {
            onFailure("Subject name cannot be empty")
            return
        }

        repository.addSubject(
            subjectName = subjectName,
            branch = branch,
            semester = semester,
            onSuccess = {
                loadSubjects(branch, semester, onFailure)
                onSuccess()
            },
            onFailure = onFailure
        )
    }

    fun deleteSubject(
        subject: Subject,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {
        repository.deleteSubject(
            subject = subject,
            onSuccess = {
                subjects.remove(subject)
                onSuccess()
            },
            onFailure = onFailure
        )
    }

    fun loadSubjects(
        branch: String,
        semester: String,
        onFailure: (String) -> Unit
    ) {
        repository.getSubjects(
            branch = branch,
            semester = semester,
            onSuccess = {
                subjects.clear()
                subjects.addAll(it)
            },
            onFailure = onFailure
        )
    }
}