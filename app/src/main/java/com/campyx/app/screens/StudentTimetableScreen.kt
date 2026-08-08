package com.campusconnect.app.screens

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.campusconnect.app.model.Timetable
import com.campusconnect.app.viewmodel.AuthViewModel
import com.campusconnect.app.viewmodel.TimetableViewModel

@Composable
fun StudentTimetableScreen() {

    val context = LocalContext.current

    val authViewModel: AuthViewModel = viewModel()

    val timetableViewModel: TimetableViewModel = viewModel()

    var timetable by remember {

        mutableStateOf<Timetable?>(null)

    }

    var branch by remember {

        mutableStateOf("")

    }

    var semester by remember {

        mutableStateOf("")

    }

    LaunchedEffect(Unit) {

        authViewModel.getCurrentUserDetails(

            onSuccess = { b, s, _ ->

                branch = b

                semester = s

                timetableViewModel.loadTimetable(

                    branch = branch,

                    semester = semester,

                    onSuccess = {

                        timetable = it

                    },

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

            "Timetable",

            style = MaterialTheme.typography.headlineMedium

        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Department : $branch")

        Text("Semester : $semester")

        Spacer(modifier = Modifier.height(24.dp))

        if (timetable == null) {

            Text("No timetable uploaded yet.")

        } else {

            Button(

                modifier = Modifier.fillMaxWidth(),

                onClick = {

                    val intent = Intent(

                        Intent.ACTION_VIEW,

                        Uri.parse(timetable!!.pdfUrl)

                    )

                    context.startActivity(intent)

                }

            ) {

                Text("Open Timetable")

            }

        }

    }

}