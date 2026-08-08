package com.campusconnect.app.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.campusconnect.app.viewmodel.SubjectsViewModel
import com.campusconnect.app.viewmodel.AuthViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete

@Composable
fun NotesManagementScreen(
    onSubjectClick: (String, String, String) -> Unit
) {

    val context = LocalContext.current

    val viewModel: SubjectsViewModel = viewModel()

    var subjectName by remember {
        mutableStateOf("")
    }
    var branch by remember {
        mutableStateOf("")
    }

    var semester by remember {
        mutableStateOf("")
    }

    var showDeleteDialog by remember {
        mutableStateOf(false)
    }

    var selectedSubject by remember {
        mutableStateOf<com.campusconnect.app.model.Subject?>(null)
    }

    val authViewModel: AuthViewModel = viewModel()

    LaunchedEffect(Unit) {

        authViewModel.getCurrentUserDetails(

            onSuccess = { userBranch, userSemester, _ ->

                branch = userBranch

                semester = userSemester

                viewModel.loadSubjects(

                    branch = branch,

                    semester = semester,

                    onFailure = {

                        Toast.makeText(
                            context,
                            it,
                            Toast.LENGTH_LONG
                        ).show()

                    }

                )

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

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            "Notes Management",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(

            value = subjectName,

            onValueChange = {
                subjectName = it
            },

            label = {
                Text("Subject Name")
            },

            modifier = Modifier.fillMaxWidth()

        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(

            modifier = Modifier.fillMaxWidth(),

            onClick = {

                viewModel.addSubject(

                    subjectName = subjectName,

                    branch = branch,

                    semester = semester,

                    onSuccess = {

                        Toast.makeText(
                            context,
                            "Subject Added",
                            Toast.LENGTH_SHORT
                        ).show()

                        subjectName = ""

                        viewModel.loadSubjects(
                            branch,
                            semester,
                            {}
                        )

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

            Text("Create Subject")

        }

        Spacer(modifier = Modifier.height(24.dp))

        LazyColumn {

            items(viewModel.subjects) {

                Card(

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)

                ) {

                    Row(

                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),

                        horizontalArrangement = Arrangement.SpaceBetween

                    ) {

                        TextButton(

                            onClick = {

                                onSubjectClick(

                                    it.subjectName,

                                    it.branch,

                                    it.semester

                                )

                            }

                        ) {

                            Text("📚 ${it.subjectName}")

                        }

                        IconButton(

                            onClick = {

                                selectedSubject = it

                                showDeleteDialog = true

                            }

                        ) {

                            Icon(

                                imageVector = Icons.Default.Delete,

                                contentDescription = "Delete Subject"

                            )

                        }

                    }

                }

            }


        }


        if (showDeleteDialog && selectedSubject != null) {

            AlertDialog(

                onDismissRequest = {

                    showDeleteDialog = false

                    selectedSubject = null

                },

                title = {

                    Text("Delete Subject")

                },

                text = {

                    Text(
                        "Delete this subject?\n\nIf the subject still contains notes, you must delete those notes first."
                    )

                },

                confirmButton = {

                    Button(

                        onClick = {

                            viewModel.deleteSubject(

                                subject = selectedSubject!!,

                                onSuccess = {

                                    Toast.makeText(

                                        context,

                                        "Subject Deleted",

                                        Toast.LENGTH_SHORT

                                    ).show()

                                    showDeleteDialog = false

                                    selectedSubject = null

                                },

                                onFailure = {

                                    Toast.makeText(

                                        context,

                                        it,

                                        Toast.LENGTH_LONG

                                    ).show()

                                    showDeleteDialog = false

                                    selectedSubject = null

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

                            selectedSubject = null

                        }

                    ) {

                        Text("Cancel")

                    }

                }

            )

        }
    }

}