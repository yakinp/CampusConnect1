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
fun UploadNotesScreen() {

    var department by remember { mutableStateOf("") }
    var semester by remember { mutableStateOf("") }
    var subject by remember { mutableStateOf("") }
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

    val departments = listOf(
        "CSE",
        "IT",
        "AIML",
        "ECE",
        "EEE",
        "Civil",
        "Mechanical"
    )

    val semesters = listOf(
        "1","2","3","4","5","6","7","8"
    )
    var departmentExpanded by remember { mutableStateOf(false) }
    var semesterExpanded by remember { mutableStateOf(false) }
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

        Spacer(modifier = Modifier.height(20.dp))

        // Department Dropdown
        ExposedDropdownMenuBox(
            expanded = departmentExpanded,
            onExpandedChange = {
                departmentExpanded = !departmentExpanded
            }
        ) {

            OutlinedTextField(
                value = department,
                onValueChange = {},
                readOnly = true,
                label = { Text("Department") },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = departmentExpanded
                    )
                },
                modifier = Modifier
                    .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                    .fillMaxWidth()
            )

            ExposedDropdownMenu(
                expanded = departmentExpanded,
                onDismissRequest = {
                    departmentExpanded = false
                }
            ) {

                departments.forEach {

                    DropdownMenuItem(
                        text = {
                            Text(it)
                        },
                        onClick = {

                            department = it
                            departmentExpanded = false

                        }
                    )

                }

            }

        }

        Spacer(modifier = Modifier.height(16.dp))

        // Semester Dropdown
        ExposedDropdownMenuBox(
            expanded = semesterExpanded,
            onExpandedChange = {
                semesterExpanded = !semesterExpanded
            }
        ) {

            OutlinedTextField(
                value = semester,
                onValueChange = {},
                readOnly = true,
                label = { Text("Semester") },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = semesterExpanded
                    )
                },
                modifier = Modifier
                    .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                    .fillMaxWidth()
            )

            ExposedDropdownMenu(
                expanded = semesterExpanded,
                onDismissRequest = {
                    semesterExpanded = false
                }
            ) {

                semesters.forEach {

                    DropdownMenuItem(
                        text = {
                            Text(it)
                        },
                        onClick = {

                            semester = it
                            semesterExpanded = false

                        }
                    )

                }

            }

        }

        Spacer(modifier = Modifier.height(20.dp))
        OutlinedTextField(
            value = subject,
            onValueChange = {
                subject = it
            },
            label = {
                Text("Subject")
            },
            modifier = Modifier.fillMaxWidth()
        )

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

                repository.uploadNote(

                    pdfUri = pdfUri!!,

                    title = title,

                    subject = subject,

                    department = department,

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