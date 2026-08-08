package com.campusconnect.app.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import com.campusconnect.app.repository.NotesRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UploadNotesScreen(

    branch: String,

    semester: String,

    subject: String

) {


    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var pdfUri by remember {
        mutableStateOf<Uri?>(null)
    }
    val repository = remember {
        NotesRepository()
    }
    val context = LocalContext.current

    var isUploading by remember {
        mutableStateOf(false)
    }


    val pdfPickerLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.GetContent()
        ) { uri ->

            pdfUri = uri


        }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        Text(
            text = "Upload Notes",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Subject: $subject",
            style = MaterialTheme.typography.titleMedium
        )

        Text(
            text = "Branch: $branch"
        )

        Text(
            text = "Semester: $semester"
        )

        Spacer(modifier = Modifier.height(20.dp))

        Spacer(modifier = Modifier.height(20.dp))



        Spacer(modifier = Modifier.height(16.dp))

        // Semester Dropdown


        Spacer(modifier = Modifier.height(20.dp))


        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = title,
            onValueChange = {
                title = it
            },
            label = {
                Text("Title")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = description,
            onValueChange = {
                description = it
            },
            label = {
                Text("Description")
            },
            modifier = Modifier.fillMaxWidth(),
            minLines = 4,
            maxLines = 6
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedButton(
            onClick = {

                pdfPickerLauncher.launch("application/pdf")

            },
            modifier = Modifier.fillMaxWidth()
        ) {

            if (pdfUri == null) {

                Text("📎 Select PDF")

            } else {

                Text("✅ PDF Selected")

            }

        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {

                if (pdfUri == null) return@Button

                isUploading = true

                if (
                    title.isBlank() ||
                    description.isBlank() ||
                    pdfUri == null
                ) {

                    Toast.makeText(
                        context,
                        "Please fill all fields",
                        Toast.LENGTH_SHORT
                    ).show()

                    return@Button
                }

                repository.uploadNote(

                    pdfUri = pdfUri!!,

                    title = title,

                    subject = subject,

                    branch = branch,

                    semester = semester,

                    description = description,

                    onSuccess = {

                        isUploading = false

                        Toast.makeText(
                            context,
                            "Note Uploaded Successfully",
                            Toast.LENGTH_SHORT
                        ).show()

                    },

                    onFailure = { message ->

                        isUploading = false

                        Toast.makeText(
                            context,
                            message,
                            Toast.LENGTH_LONG
                        ).show()

                    }

                )

            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Upload Notes")

        }

        Spacer(modifier = Modifier.height(20.dp))

    }
}

