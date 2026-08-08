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
import com.campusconnect.app.viewmodel.AuthViewModel
import com.campusconnect.app.viewmodel.SubjectsViewModel

@Composable
fun StudentSubjectsScreen(

    onSubjectClick: (String, String, String) -> Unit

) {

    val context = LocalContext.current

    val authViewModel: AuthViewModel = viewModel()

    val subjectsViewModel: SubjectsViewModel = viewModel()

    var branch by remember { mutableStateOf("") }

    var semester by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {

        authViewModel.getCurrentUserDetails(

            onSuccess = { b, s, _ ->

                branch = b

                semester = s

                subjectsViewModel.loadSubjects(

                    branch,

                    semester,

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
            .padding(16.dp)

    ) {

        Text(

            "Subjects",

            style = MaterialTheme.typography.headlineMedium

        )

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn {

            items(subjectsViewModel.subjects) { subject ->

                Card(

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),

                    onClick = {

                        onSubjectClick(

                            subject.subjectName,

                            subject.branch,

                            subject.semester

                        )

                    }

                ) {

                    Text(

                        text = "📚 ${subject.subjectName}",

                        modifier = Modifier.padding(18.dp)

                    )

                }

            }

        }

    }

}