package com.campyx.app.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
@Composable
fun ProfileScreen(
    onLogout: () -> Unit
) {

    val auth = FirebaseAuth.getInstance()
    val firestore = FirebaseFirestore.getInstance()

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var department by remember { mutableStateOf("") }
    var semester by remember { mutableStateOf("") }
    var role by remember { mutableStateOf("") }
    var showDeleteDialog by remember { mutableStateOf(false) }
    var isDeleting by remember { mutableStateOf(false) }
    val context = LocalContext.current

    LaunchedEffect(Unit) {

        val uid = auth.currentUser?.uid ?: return@LaunchedEffect

        firestore.collection("users")
            .document(uid)
            .get()
            .addOnSuccessListener {

                name = it.getString("name") ?: ""
                email = it.getString("email") ?: ""
                department = it.getString("department") ?: ""
                semester = it.getString("semester") ?: ""
                role = it.getString("role") ?: ""

            }

    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        Icon(
            imageVector = Icons.Default.AccountCircle,
            contentDescription = null,
            modifier = Modifier.size(120.dp),
            tint = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = name,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = email,
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(30.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                ProfileItem(
                    Icons.Default.School,
                    "Department",
                    department
                )

                ProfileItem(
                    Icons.Default.DateRange,
                    "Semester",
                    semester
                )

                ProfileItem(
                    Icons.Default.Person,
                    "Role",
                    role
                )

            }

        }

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = {

                auth.signOut()
                onLogout()

            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Icon(Icons.Default.Logout, null)

            Spacer(modifier = Modifier.width(8.dp))

            Text("Logout")

        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = {
                showDeleteDialog = true
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Icon(
                Icons.Default.Delete,
                contentDescription = null
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text("Delete Account")

        }

    }
    if (showDeleteDialog) {

        AlertDialog(
            onDismissRequest = {
                showDeleteDialog = false
            },

            title = {
                Text("Delete Account")
            },

            text = {
                Text(
                    "This will permanently delete your account and data. This action cannot be undone."
                )
            },

            confirmButton = {

                Button(
                    onClick = {

                        isDeleting = true

                        val user = auth.currentUser
                        val uid = user?.uid

                        if (uid != null && user != null) {

                            firestore.collection("users")
                                .document(uid)
                                .delete()
                                .addOnSuccessListener {

                                    user.delete()
                                        .addOnSuccessListener {

                                            Toast.makeText(
                                                context,
                                                "Account deleted successfully",
                                                Toast.LENGTH_LONG
                                            ).show()

                                            auth.signOut()

                                            isDeleting = false
                                            showDeleteDialog = false

                                            onLogout()

                                        }
                                        .addOnFailureListener {

                                            isDeleting = false

                                            Toast.makeText(
                                                context,
                                                it.message ?: "Failed to delete account",
                                                Toast.LENGTH_LONG
                                            ).show()

                                        }

                                }
                                .addOnFailureListener {

                                    isDeleting = false

                                    Toast.makeText(
                                        context,
                                        "Failed to remove user data",
                                        Toast.LENGTH_LONG
                                    ).show()

                                }

                        }

                    }
                ) {

                    if (isDeleting) {

                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            strokeWidth = 2.dp
                        )

                    } else {

                        Text("Delete")

                    }

                }

            },

            dismissButton = {

                TextButton(
                    onClick = {
                        showDeleteDialog = false
                    }
                ) {

                    Text("Cancel")

                }

            }

        )

    }
}
@Composable
fun ProfileItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    value: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),

        verticalAlignment = Alignment.CenterVertically
    ) {

        Icon(
            imageVector = icon,
            contentDescription = null
        )

        Spacer(modifier = Modifier.width(16.dp))

        Column {

            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium
            )

            Text(
                text = value,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold
            )

        }

    }
}

