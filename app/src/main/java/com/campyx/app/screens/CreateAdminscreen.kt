package com.campusconnect.app.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.campusconnect.app.constants.Departments
import com.campusconnect.app.constants.Semesters

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateAdminScreen() {

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    var expanded by remember { mutableStateOf(false) }

    var selectedBranch by remember {
        mutableStateOf("")
    }

    val selectedSemesters =
        remember {
            mutableStateListOf<String>()
        }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(
                rememberScrollState()
            )
    ) {

        Text(
            text = "Create Admin",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = name,
            onValueChange = {
                name = it
            },
            label = {
                Text("Admin Name")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
            },
            label = {
                Text("Admin Email")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
            },
            label = {
                Text("Password")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = {
                expanded = !expanded
            }
        ) {

            OutlinedTextField(
                value = selectedBranch,
                onValueChange = {},
                readOnly = true,

                label = {
                    Text("Branch")
                },

                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = expanded
                    )
                },

                modifier = Modifier
                    .menuAnchor(
                        ExposedDropdownMenuAnchorType.PrimaryNotEditable
                    )
                    .fillMaxWidth()
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = {
                    expanded = false
                }
            ) {

                Departments.list.forEach { branch ->

                    DropdownMenuItem(

                        text = {
                            Text(branch)
                        },

                        onClick = {

                            selectedBranch = branch
                            expanded = false

                        }

                    )

                }

            }

        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            "Semester Access",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(10.dp))
        Semesters.list.forEach { semester ->

            Row(
                modifier = Modifier.fillMaxWidth()
            ) {

                Checkbox(
                    checked = selectedSemesters.contains(semester),

                    onCheckedChange = { checked ->

                        if (checked) {

                            if (!selectedSemesters.contains(semester)) {
                                selectedSemesters.add(semester)
                            }

                        } else {

                            selectedSemesters.remove(semester)

                        }

                    }
                )

                Text(
                    text = semester,
                    modifier = Modifier.padding(top = 12.dp)
                )

            }

        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(

            onClick = {

                /*
                 Firebase Code
                 -----------------------
                 Step 1
                 Check current admin count

                 Step 2
                 If admin count >= 20
                 Show:
                 "Maximum Admin Limit Reached"

                 Step 3
                 Create Firebase Authentication Account

                 Step 4
                 Save in Firestore

                 role = admin

                 adminType = department_admin

                 branch = selectedBranch

                 semesterAccess = selectedSemesters

                 Step 5
                 Increase Admin Count
                 */

            },

            modifier = Modifier.fillMaxWidth()

        ) {

            Text("Create Admin")

        }

        Spacer(modifier = Modifier.height(20.dp))

    }

}