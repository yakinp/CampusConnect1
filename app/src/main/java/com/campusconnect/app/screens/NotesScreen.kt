package com.campusconnect.app.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.campusconnect.app.model.Note
import com.campusconnect.app.viewmodel.AuthViewModel
import com.campusconnect.app.viewmodel.NotesViewModel
import com.campusconnect.app.components.NoteCard

@Composable
fun NotesScreen() {

    val authViewModel: AuthViewModel = viewModel()
    val notesViewModel: NotesViewModel = viewModel()

    val context = LocalContext.current

    var isLoading by remember {
        mutableStateOf(true)
    }

    val notes = notesViewModel.notes

    LaunchedEffect(Unit) {

        val uid = authViewModel.getCurrentUser()?.uid

        if (uid == null) {
            isLoading = false
            return@LaunchedEffect
        }

        authViewModel.getStudentDetails(

            uid,

            onSuccess = { branch, semester ->

                notesViewModel.loadNotes(

                    branch = branch,
                    semester = semester,

                    onFailure = {
                        isLoading = false
                    }

                )

                isLoading = false

            },

            onFailure = {

                isLoading = false

            }

        )

    }

    LaunchedEffect(Unit) {

        val uid : String = authViewModel
            .getCurrentUser()
            ?.uid ?:""

        if (uid.isEmpty()) {

            isLoading = false

            Toast.makeText(
                context,
                "User not logged in",
                Toast.LENGTH_SHORT
            ).show()

            return@LaunchedEffect
        }

        if (uid == null) {

            isLoading = false

            Toast.makeText(
                context,
                "User not logged in",
                Toast.LENGTH_SHORT
            ).show()

            return@LaunchedEffect

        }

        authViewModel.getStudentDetails(

            uid = uid,

            onSuccess = { branch, semester ->

                Toast.makeText(
                    context,
                    "Branch = $branch, Semester = $semester",
                    Toast.LENGTH_LONG
                ).show()

                notesViewModel.loadNotes(

                    branch = branch,

                    semester = semester,

                    onFailure = {

                        isLoading = false

                        Toast.makeText(
                            context,
                            it,
                            Toast.LENGTH_LONG
                        ).show()

                    }

                )

                isLoading = false

            },

            onFailure = {

                isLoading = false

                Toast.makeText(
                    context,
                    it,
                    Toast.LENGTH_LONG
                ).show()

            }

        )

    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        if (isLoading) {

            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center)
            )

        } else {

            if (notes.isEmpty()) {

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = "No Notes Available",
                        style = MaterialTheme.typography.headlineSmall
                    )

                }

            } else {

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp)
                ) {

                    items(notes) { note ->

                        NoteCard(

                            note = note,

                            onOpenPdf = {

                                Toast.makeText(

                                    context,

                                    "Opening PDF soon...",

                                    Toast.LENGTH_SHORT

                                ).show()

                            }

                        )

                    }

                }

            }

        }

    }

}