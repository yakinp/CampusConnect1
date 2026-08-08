package com.campyx.app.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import androidx.compose.material.icons.filled.Delete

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

                val currentUser = FirebaseAuth.getInstance().currentUser

                currentUser?.let { user ->

                    FirebaseFirestore.getInstance()
                        .collection("users")
                        .document(user.uid)
                        .delete()
                        .addOnSuccessListener {

                            user.delete()
                                .addOnSuccessListener {

                                    FirebaseAuth.getInstance().signOut()
                                    onLogout()

                                }
                                .addOnFailureListener { e ->

                                    android.util.Log.e("DELETE", e.message ?: "Unknown error")

                                }
                            println("DELETE SUCCESS")

                        }

                }

            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Icon(Icons.Default.Delete, null)

            Spacer(modifier = Modifier.width(8.dp))

            Text("Delete Account")

        }
    }
}
