package com.campusconnect.app.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.campusconnect.app.model.Note
import com.campusconnect.app.repository.NotesRepository

class NotesViewModel : ViewModel() {

    private val repository = NotesRepository()

    val notes = mutableStateListOf<Note>()

    fun loadNotesBySubject(

        branch: String,

        semester: String,

        subject: String,

        onFailure: (String) -> Unit

    ) {

        repository.getNotesBySubject(

            branch = branch,

            semester = semester,

            subject = subject,

            onSuccess = {

                notes.clear()

                notes.addAll(it)

            },

            onFailure = onFailure

        )

    }

    fun updateNote(

        note: Note,

        onSuccess: () -> Unit,

        onFailure: (String) -> Unit

    ) {

        repository.updateNote(

            note = note,

            onSuccess = {

                val index = notes.indexOfFirst {

                    it.id == note.id

                }

                if (index != -1) {

                    notes[index] = note

                }

                onSuccess()

            },

            onFailure = onFailure

        )

    }

    fun deleteNote(

        note: Note,

        onSuccess: () -> Unit,

        onFailure: (String) -> Unit

    ) {

        repository.deleteNote(

            note = note,

            onSuccess = {

                notes.remove(note)

                onSuccess()

            },

            onFailure = onFailure

        )

    }

    fun loadNotes(
        branch: String,
        semester: String,
        onFailure: (String) -> Unit
    ) {

        repository.getNotes(

            branch = branch,

            semester = semester,

            onSuccess = {

                notes.clear()
                notes.addAll(it)

            },

            onFailure = onFailure

        )

    }

}

