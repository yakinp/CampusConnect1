package com.campusconnect.app.screens

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.campusconnect.app.components.NoteCard
import com.campusconnect.app.viewmodel.NotesViewModel

@Composable
fun StudentSubjectNotesScreen(

    subject: String,

    branch: String,

    semester: String

) {

    val context = LocalContext.current

    val notesViewModel: NotesViewModel = viewModel()

    LaunchedEffect(Unit) {

        android.util.Log.d(
            "StudentNotes",
            "branch=$branch semester=$semester subject=$subject"
        )

        notesViewModel.loadNotesBySubject(

            branch = branch,

            semester = semester,

            subject = subject,

            onFailure = {

                Toast.makeText(
                    context,
                    it,
                    Toast.LENGTH_LONG
                ).show()

            }

        )

    }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)

    ) {

        Text(

            text = subject,

            style = MaterialTheme.typography.headlineMedium

        )
        Text("Branch: $branch")
        Text("Semester: $semester")
        Text("Subject: $subject")
        Text("Notes Loaded: ${notesViewModel.notes.size}")

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn {

            items(notesViewModel.notes) { note ->

                NoteCard(

                    note = note,

                    onOpenPdf = {

                        val intent = Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse(note.pdfUrl)
                        ).apply {
                            setDataAndType(
                                Uri.parse(note.pdfUrl),
                                "application/pdf"
                            )
                        }

                        val chooser = Intent.createChooser(
                            intent,
                            "Open PDF with"
                        )

                        try {
                            context.startActivity(chooser)
                        } catch (e: Exception) {
                            Toast.makeText(
                                context,
                                "No PDF viewer found.",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                    }

                )

            }

        }

    }

}