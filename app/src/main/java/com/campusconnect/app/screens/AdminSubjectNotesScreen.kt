package com.campusconnect.app.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.LaunchedEffect
import com.campusconnect.app.viewmodel.NotesViewModel
import com.campusconnect.app.components.NoteCard
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import android.content.Intent
import android.net.Uri
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue




@Composable
fun AdminSubjectNotesScreen(

    subject: String,

    branch: String,

    semester: String,

    onUploadNote: (String, String, String) -> Unit

) {
    val context = LocalContext.current

    val notesViewModel: NotesViewModel = viewModel()

    var showEditDialog by remember {
        mutableStateOf(false)
    }

    var editTitle by remember {
        mutableStateOf("")
    }

    var editDescription by remember {
        mutableStateOf("")
    }

    var showDeleteDialog by remember {
        mutableStateOf(false)
    }

    var selectedNote by remember {
        mutableStateOf<com.campusconnect.app.model.Note?>(null)
    }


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
            .padding(20.dp)

    ) {

        Text(

            text = subject,

            style = MaterialTheme.typography.headlineMedium

        )

        Spacer(modifier = Modifier.height(12.dp))

        Text("Branch : $branch")

        Text("Semester : $semester")

        Spacer(modifier = Modifier.height(24.dp))

        Button(

            modifier = Modifier.fillMaxWidth(),

            onClick = {

                onUploadNote(

                    subject,

                    branch,

                    semester

                )

            }

        ) {

            Text("Upload Note")

        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Notes",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn {

            items(notesViewModel.notes) { note ->

                Card(

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)

                ) {

                    Column(

                        modifier = Modifier.padding(16.dp)

                    ) {

                        Text(
                            text = note.title,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(note.description)

                        Spacer(modifier = Modifier.height(16.dp))

                        Row(

                            modifier = Modifier.fillMaxWidth(),

                            horizontalArrangement = Arrangement.SpaceBetween

                        ) {

                            Button(

                                onClick = {

                                    val intent = Intent(

                                        Intent.ACTION_VIEW,

                                        Uri.parse(note.pdfUrl)

                                    )

                                    context.startActivity(intent)

                                }

                            ) {

                                Text("Open PDF")

                            }

                            OutlinedButton(

                                onClick = {

                                    selectedNote = note

                                    editTitle = note.title

                                    editDescription = note.description

                                    showEditDialog = true

                                }

                            ) {

                                Text("Edit")

                            }

                            OutlinedButton(

                                onClick = {

                                    selectedNote = note

                                    showDeleteDialog = true

                                }

                            ) {

                                Text("Delete")

                            }

                        }
                        if (showDeleteDialog && selectedNote != null) {

                            AlertDialog(

                                onDismissRequest = {

                                    showDeleteDialog = false

                                },

                                title = {

                                    Text("Delete Note")

                                },

                                text = {

                                    Text("Are you sure you want to delete this note? This action cannot be undone.")

                                },

                                confirmButton = {

                                    Button(

                                        onClick = {

                                            notesViewModel.deleteNote(

                                                note = selectedNote!!,

                                                onSuccess = {

                                                    Toast.makeText(

                                                        context,

                                                        "Note Deleted",

                                                        Toast.LENGTH_SHORT

                                                    ).show()

                                                    showDeleteDialog = false
                                                    selectedNote = null

                                                },

                                                onFailure = {

                                                    Toast.makeText(

                                                        context,

                                                        it,

                                                        Toast.LENGTH_LONG

                                                    ).show()

                                                }

                                            )

                                        }

                                    ) {

                                        Text("Delete")

                                    }

                                },


                                dismissButton = {

                                    OutlinedButton(

                                        onClick = {

                                            showDeleteDialog = false
                                            selectedNote = null

                                        }

                                    ) {

                                        Text("Cancel")

                                    }

                                }

                            )

                        }
                    }

                }

            }

        }

    }

    if (showEditDialog && selectedNote != null) {

        AlertDialog(

            onDismissRequest = {

                showEditDialog = false

            },

            title = {

                Text("Edit Note")

            },

            text = {

                Column {

                    OutlinedTextField(

                        value = editTitle,

                        onValueChange = {

                            editTitle = it

                        },

                        label = {

                            Text("Title")

                        }

                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(

                        value = editDescription,

                        onValueChange = {

                            editDescription = it

                        },

                        label = {

                            Text("Description")

                        },

                        minLines = 3

                    )

                }

            },

            confirmButton = {

                Button(

                    onClick = {

                        val updatedNote = selectedNote!!.copy(

                            title = editTitle,

                            description = editDescription

                        )

                        notesViewModel.updateNote(

                            note = updatedNote,

                            onSuccess = {

                                Toast.makeText(

                                    context,

                                    "Note Updated",

                                    Toast.LENGTH_SHORT

                                ).show()

                                selectedNote = null

                                showEditDialog = false

                            },

                            onFailure = {

                                Toast.makeText(

                                    context,

                                    it,

                                    Toast.LENGTH_LONG

                                ).show()

                            }

                        )

                    }

                ) {

                    Text("Save")

                }

            },

            dismissButton = {

                OutlinedButton(

                    onClick = {

                        showEditDialog = false

                        selectedNote = null

                    }

                ) {

                    Text("Cancel")

                }

            }

        )

    }
}