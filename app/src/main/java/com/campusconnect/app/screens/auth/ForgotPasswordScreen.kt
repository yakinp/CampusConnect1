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
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.campusconnect.app.viewmodel.AuthViewModel

@Composable
fun ForgotPasswordScreen(

    onBack: () -> Unit

) {

    var email by remember { mutableStateOf("") }

    val authViewModel: AuthViewModel = viewModel()

    val context = LocalContext.current

    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ) {

        Text(

            text = "Forgot Password",

            style = MaterialTheme.typography.headlineMedium

        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(

            value = email,

            onValueChange = {

                email = it

            },

            label = {

                Text("Email")

            },

            keyboardOptions = KeyboardOptions(

                keyboardType = KeyboardType.Email

            ),

            modifier = Modifier.fillMaxWidth()

        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(

            modifier = Modifier.fillMaxWidth(),

            onClick = {

                authViewModel.forgotPassword(

                    email = email,

                    onSuccess = {

                        Toast.makeText(

                            context,

                            "Password reset email sent",

                            Toast.LENGTH_LONG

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

            Text("Send Reset Link")

        }

        Spacer(modifier = Modifier.height(12.dp))

        TextButton(

            onClick = onBack

        ) {

            Text("Back to Login")

        }

    }

}