package com.campusconnect.app.screens

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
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
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp)

    ) {

        Text(

            text = subject,

            style = MaterialTheme.typography.headlineLarge,

            fontWeight = FontWeight.Bold,

            color = MaterialTheme.colorScheme.onBackground

        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "$branch • Semester $semester",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(24.dp))

        if (notesViewModel.notes.isEmpty()) {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {

                Text(
                    text = "📚 No notes available",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

            }

        } else {

            LazyColumn(

                verticalArrangement = Arrangement.spacedBy(16.dp)

            ) {

                items(notesViewModel.notes) { note ->

                    Card(

                        shape = RoundedCornerShape(24.dp),

                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        ),

                        elevation = CardDefaults.cardElevation(8.dp)

                    ) {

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

    }

}