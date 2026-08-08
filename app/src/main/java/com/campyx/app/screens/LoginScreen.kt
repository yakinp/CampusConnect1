package com.campyx.app.screens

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.material.icons.Icons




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

        Icon(
            imageVector = Icons.Default.AccountCircle,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(70.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Your Campus, Connected.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(36.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            label = { Text("Email") },
            leadingIcon = {
                Icon(Icons.Default.Email, contentDescription = null)
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            label = { Text("Password") },

            leadingIcon = {
                Icon(Icons.Default.Lock, contentDescription = null)
            },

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

            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),

            shape = RoundedCornerShape(18.dp),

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

                                        FirebaseAuth.getInstance().signOut()

                                        Toast.makeText(
                                            context,
                                            "Account not found. Please create account again.",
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

            Text(
                text = "Login",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            HorizontalDivider(
                modifier = Modifier.weight(1f)
            )

            Text(
                text = "  OR  ",
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            HorizontalDivider(
                modifier = Modifier.weight(1f)
            )

        }

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedButton(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),

            shape = RoundedCornerShape(18.dp),

            onClick = {
                // Google Sign-In
            }

        ) {

            Icon(
                imageVector = Icons.Default.AccountCircle,
                contentDescription = null
            )

            Spacer(modifier = Modifier.width(10.dp))

            Text("Continue with Google")

        }

        Spacer(modifier = Modifier.height(12.dp))

        TextButton(
            onClick = {
                // Forgot Password
            }
        ) {

            Text("Forgot Password?")

        }

        TextButton(
            onClick = onRegisterClick
        ) {

            Text("Create Account")

        }
    }

}