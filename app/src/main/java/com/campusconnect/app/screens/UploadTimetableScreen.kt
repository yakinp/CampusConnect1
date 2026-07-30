package com.campusconnect.app.screens

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.campusconnect.app.viewmodel.AuthViewModel
import com.campusconnect.app.viewmodel.TimetableViewModel

@Composable
fun UploadTimetableScreen() {

    val context = LocalContext.current

    val authViewModel: AuthViewModel = viewModel()

    val timetableViewModel: TimetableViewModel = viewModel()

    var branch by remember { mutableStateOf("") }

    var semester by remember { mutableStateOf("") }

    var pdfUri by remember {

        mutableStateOf<Uri?>(null)

    }

    val pdfPicker = rememberLauncherForActivityResult(

        contract = ActivityResultContracts.GetContent()

    ) {

        pdfUri = it

    }

    LaunchedEffect(Unit) {

        authViewModel.getCurrentUserDetails(

            onSuccess = { b, s, _ ->

                branch = b

                semester = s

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

            .verticalScroll(rememberScrollState())

            .padding(20.dp)

    ) {

        Text(

            "Upload Timetable",

            style = MaterialTheme.typography.headlineMedium

        )

        Spacer(modifier = Modifier.height(12.dp))

        Text("Branch : $branch")

        Text("Semester : $semester")

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedButton(

            modifier = Modifier.fillMaxWidth(),

            onClick = {

                pdfPicker.launch("application/pdf")

            }

        ) {

            Text(

                if (pdfUri == null)

                    "Select PDF"

                else

                    "PDF Selected"

            )

        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(

            modifier = Modifier.fillMaxWidth(),

            onClick = {

                if (pdfUri == null) {

                    Toast.makeText(

                        context,

                        "Select a PDF",

                        Toast.LENGTH_SHORT

                    ).show()

                    return@Button

                }

                timetableViewModel.uploadTimetable(

                    pdfUri = pdfUri!!,

                    branch = branch,

                    semester = semester,

                    onSuccess = {

                        Toast.makeText(

                            context,

                            "Timetable Uploaded",

                            Toast.LENGTH_SHORT

                        ).show()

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

            Text("Upload Timetable")

        }

    }

}