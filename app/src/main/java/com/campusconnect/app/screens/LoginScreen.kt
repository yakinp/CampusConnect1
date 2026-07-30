package com.campusconnect.app.screens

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
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import androidx.compose.ui.tooling.preview.Preview




@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LoginScreenV2Preview() {
    LoginScreen(
        onRegisterClick = {},

        onNavigateToStudent = {},
        onNavigateToAdmin = {},
        onNavigateToSuperAdmin = {}
    )
}

@Composable
fun LoginScreen(

    onRegisterClick: () -> Unit,

    onNavigateToStudent: () -> Unit,

    onNavigateToAdmin: () -> Unit,

    onNavigateToSuperAdmin: () -> Unit

) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    val auth = FirebaseAuth.getInstance()
    val firestore = FirebaseFirestore.getInstance()
    val context = LocalContext.current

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

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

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

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            modifier = Modifier.fillMaxWidth(),

            onClick = {

                auth.signInWithEmailAndPassword(email, password)

                    .addOnSuccessListener {

                        val uid = auth.currentUser!!.uid

                        firestore.collection("users")
                            .document(uid)
                            .get()

                            .addOnSuccessListener { document ->

                                val role = document.getString("role")

                                when (role) {

                                    "student" -> {

                                        Toast.makeText(
                                            context,
                                            "Student Login",
                                            Toast.LENGTH_SHORT
                                        ).show()

                                        onNavigateToStudent()

                                    }

                                    "admin" -> {

                                        Toast.makeText(
                                            context,
                                            "Admin Login",
                                            Toast.LENGTH_SHORT
                                        ).show()

                                        onNavigateToAdmin()

                                    }

                                    "super_admin" -> {

                                        Toast.makeText(
                                            context,
                                            "Super Admin Login",
                                            Toast.LENGTH_SHORT
                                        ).show()

                                        onNavigateToSuperAdmin()

                                    }

                                    else -> {

                                        Toast.makeText(
                                            context,
                                            "Role not found",
                                            Toast.LENGTH_LONG
                                        ).show()

                                    }

                                }

                            }

                    }

                    .addOnFailureListener {

                        Toast.makeText(
                            context,
                            it.message,
                            Toast.LENGTH_LONG
                        ).show()

                    }

            }

        ) {

            Text("Login")

        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "────────  OR  ────────"
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedButton(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                // Google Sign-In (next step)
            }
        ) {

            Text("Continue with Google")

        }

        Spacer(modifier = Modifier.height(12.dp))

        TextButton(
            onClick = onRegisterClick
        ) {

            Text("Create Account")

        }

    }

}