package com.campusconnect.app.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.google.firebase.auth.FirebaseAuth

@Composable
fun AdminProfileScreen(
    onLogout: () -> Unit
) {

    val user = FirebaseAuth.getInstance().currentUser

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = "Admin Profile",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Icon(Icons.Default.Person, null)

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = user?.displayName ?: "Admin",
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                Row {
                    Icon(Icons.Default.Email, null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(user?.email ?: "")
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row {
                    Icon(Icons.Default.School, null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Department Admin")
                }

            }

        }

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedButton(
            onClick = {
                // Change password later
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.Logout, null)

            Spacer(modifier = Modifier.width(8.dp))
            Text("Logout")
        }
    }
}
