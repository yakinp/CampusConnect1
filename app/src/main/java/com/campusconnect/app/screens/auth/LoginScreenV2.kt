package com.campusconnect.app.screens.auth

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.campusconnect.app.viewmodel.AuthViewModel

@Composable
fun LoginScreenV2(

    onRegisterClick: () -> Unit,

    onForgotPassword: () -> Unit,

    onNavigateToStudent: () -> Unit,

    onNavigateToAdmin: () -> Unit,

    onNavigateToSuperAdmin: () -> Unit

) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }

    val authViewModel: AuthViewModel = viewModel()
    val context = LocalContext.current

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "CampusConnect",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(32.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                modifier = Modifier.fillMaxWidth(),
                visualTransformation =
                    if (passwordVisible)
                        VisualTransformation.None
                    else
                        PasswordVisualTransformation(),

                trailingIcon = {

                    TextButton(
                        onClick = {
                            passwordVisible = !passwordVisible
                        }
                    ) {
                        Text(
                            if (passwordVisible)
                                "Hide"
                            else
                                "Show"
                        )
                    }

                }

            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {

                    if (email.isBlank() || password.isBlank()) {

                        Toast.makeText(
                            context,
                            "Please fill all fields",
                            Toast.LENGTH_SHORT
                        ).show()

                        return@Button
                    }

                    isLoading = true

                    authViewModel.login(
                        email,
                        password,

                        onSuccess = {

                            val uid = authViewModel
                                .getCurrentUser()
                                ?.uid ?: return@login

                            authViewModel.getUserRole(uid) { role ->

                                isLoading = false

                                when (role) {

                                    "student" -> onNavigateToStudent()

                                    "admin" -> onNavigateToAdmin()

                                    "super_admin" -> onNavigateToSuperAdmin()

                                    else -> {

                                        Toast.makeText(
                                            context,
                                            "Role not found",
                                            Toast.LENGTH_LONG
                                        ).show()

                                    }

                                }

                            }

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

            ) {

                Text("Login")

            }

            Spacer(modifier = Modifier.height(20.dp))

            Text("──────── OR ────────")

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedButton(
                modifier = Modifier.fillMaxWidth(),
                onClick = {

                    Toast.makeText(
                        context,
                        "Google Sign-In coming soon",
                        Toast.LENGTH_SHORT
                    ).show()

                }
            ) {

                Text("Continue with Google")

            }

            Spacer(modifier = Modifier.height(12.dp))

            TextButton(
                onClick = onForgotPassword
            ) {

                Text("Forgot Password?")

            }

            TextButton(
                onClick = onRegisterClick
            ) {

                Text("Create Account")

            }

        }

        if (isLoading) {

            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center)
            )

        }

    }

}