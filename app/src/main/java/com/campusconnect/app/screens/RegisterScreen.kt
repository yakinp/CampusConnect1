package com.campusconnect.app.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.campusconnect.app.constants.Roles
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.DropdownMenuItem



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(
    onBackToLogin: () -> Unit
) {

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var branch by remember { mutableStateOf("") }
    var semester by remember { mutableStateOf("") }

    var branchExpanded by remember { mutableStateOf(false) }
    var semesterExpanded by remember { mutableStateOf(false) }

    val branches = listOf(
        // Traditional Branches
        "Civil Engineering (CE)",
        "Computer Science & Engineering (CSE)",
        "Computer Technology (CT)",
        "Electrical Engineering (EE)",
        "Electronics & Communication Engineering (ECE)",
        "Electronics & Telecommunications Engineering (ETC)",
        "Information Technology (IT)",
        "Mechanical Engineering (ME)",

        // Emerging Branches
        "Artificial Intelligence & Data Science (AIDS)",
        "Industrial IoT (IIoT)",
        "Robotics & Artificial Intelligence (RAI)",

        // Rare Branches
        "Aeronautical Engineering",
        "Biotechnology",
        "Chemical Engineering"
    )

    val semesters = listOf(
        "1","2","3","4","5","6","7","8"
    )
    var rollNo by remember { mutableStateOf("") }

    val auth = FirebaseAuth.getInstance()
    val db = FirebaseFirestore.getInstance()
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Create Account",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Full Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("College Email") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        ExposedDropdownMenuBox(
            expanded = branchExpanded,
            onExpandedChange = {
                branchExpanded = !branchExpanded
            }
        ) {

            OutlinedTextField(
                value = branch,
                onValueChange = {},
                readOnly = true,
                label = { Text("Branch") },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = branchExpanded)
                },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )

            DropdownMenu(
                expanded = branchExpanded,
                onDismissRequest = {
                    branchExpanded = false
                }
            ) {

                branches.forEach {

                    DropdownMenuItem(
                        text = {
                            Text(it)
                        },
                        onClick = {

                            branch = it
                            branchExpanded = false

                        }
                    )

                }

            }

        }

        Spacer(modifier = Modifier.height(12.dp))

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
                label = {
                    Text("Semester")
                },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = semesterExpanded
                    )
                },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )

            DropdownMenu(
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

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = rollNo,
            onValueChange = { rollNo = it },
            label = { Text("Roll Number") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))
        Button(
            onClick = {

                Toast.makeText(
                    context,
                    "Create Account Clicked",
                    Toast.LENGTH_SHORT
                ).show()

                auth.createUserWithEmailAndPassword(email.trim(), password)
                    .addOnCompleteListener { task ->

                        if (task.isSuccessful) {

                            val uid = auth.currentUser!!.uid
                            auth.currentUser?.sendEmailVerification()
                                ?.addOnSuccessListener {

                                    Toast.makeText(
                                        context,
                                        "Verification email sent. Please check your inbox.",
                                        Toast.LENGTH_LONG
                                    ).show()

                                }
                                ?.addOnFailureListener {

                                    Toast.makeText(
                                        context,
                                        it.message,
                                        Toast.LENGTH_LONG
                                    ).show()

                                }
                            val year = when (semester.toInt()) {

                                1, 2 -> "1"

                                3, 4 -> "2"

                                5, 6 -> "3"

                                7, 8 -> "4"

                                else -> "1"

                            }

                            val user = hashMapOf(

                                "name" to name,
                                "email" to email,
                                "branch" to branch,
                                "semester" to semester,
                                "year" to year,
                                "rollNo" to rollNo,
                                "role" to Roles.STUDENT,
                                "adminType" to "",
                                "department" to branch,
                                "semesterAccess" to emptyList<String>()
                            )

                            db.collection("users")
                                .document(uid)
                                .set(user)
                                .addOnSuccessListener {

                                    Toast.makeText(
                                        context,
                                        "Registration successful. Please verify your email before logging in.",
                                        Toast.LENGTH_SHORT
                                    ).show()

                                    onBackToLogin()

                                }
                                .addOnFailureListener {

                                    Toast.makeText(
                                        context,
                                        "User created but data not saved",
                                        Toast.LENGTH_LONG
                                    ).show()

                                }

                        } else {

                            Toast.makeText(
                                context,
                                task.exception?.message ?: "Registration Failed",
                                Toast.LENGTH_LONG
                            ).show()

                        }

                    }

            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Create Account")

        }

        Spacer(modifier = Modifier.height(12.dp))

        TextButton(
            onClick = onBackToLogin
        ) {
            Text("Already have an account? Login")
        }

    }

}