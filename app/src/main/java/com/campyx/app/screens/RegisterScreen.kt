package com.campyx.app.screens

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
import com.campyx.app.constants.Roles
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.foundation.background
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock

import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Badge
import android.content.Intent
import android.provider.Settings
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.Alignment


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

    var passwordVisible by remember { mutableStateOf(false) }

    var isRegistering by remember { mutableStateOf(false) }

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
    var showVerifyDialog by remember { mutableStateOf(false) }
    var registeredEmail by remember { mutableStateOf("") }
    var emailAppOpened by remember { mutableStateOf(false) }

    val lifecycleOwner = LocalLifecycleOwner.current

    DisposableEffect(lifecycleOwner, emailAppOpened, showVerifyDialog) {

        val observer = LifecycleEventObserver { _, event ->

            if (
                event == Lifecycle.Event.ON_RESUME &&
                emailAppOpened &&
                showVerifyDialog
            ) {

                auth.currentUser?.reload()
                    ?.addOnCompleteListener {

                        val user = auth.currentUser

                        if (user?.isEmailVerified == true) {

                            showVerifyDialog = false
                            emailAppOpened = false

                            auth.signOut()

                            onBackToLogin()

                        } else {

                            Toast.makeText(
                                context,
                                "Please verify your email first.",
                                Toast.LENGTH_LONG
                            ).show()

                        }

                    }

            }

        }

        lifecycleOwner.lifecycle.addObserver(observer)

        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }

    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 28.dp)
            .verticalScroll(rememberScrollState()),
    ) {

        Spacer(modifier = Modifier.height(60.dp))

        Text(
            text = "Create Account",
            style = MaterialTheme.typography.displaySmall,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Join CampyX and explore your campus in a smarter way.",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(28.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            placeholder = {
                Text("Full Name")
            },
            leadingIcon = {
                Icon(
                    Icons.Outlined.Person,
                    null
                )
            },
            singleLine = true,
            shape = RoundedCornerShape(20.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                focusedBorderColor = MaterialTheme.colorScheme.outline,
                unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(62.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            placeholder = {
                Text("Email")
            },
            leadingIcon = {
                Icon(
                    Icons.Outlined.Email,
                    null
                )
            },
            singleLine = true,
            shape = RoundedCornerShape(20.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                focusedBorderColor = MaterialTheme.colorScheme.outline,
                unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(62.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            placeholder = {
                Text("Set Password")
            },
            leadingIcon = {
                Icon(
                    Icons.Outlined.Lock,
                    null
                )
            },
            trailingIcon = {

                IconButton(
                    onClick = {
                        passwordVisible = !passwordVisible
                    }
                ) {

                    Icon(
                        if (passwordVisible)
                            Icons.Outlined.Visibility
                        else
                            Icons.Outlined.VisibilityOff,
                        null
                    )

                }

            },
            visualTransformation =
                if (passwordVisible)
                    androidx.compose.ui.text.input.VisualTransformation.None
                else
                    PasswordVisualTransformation(),
            singleLine = true,
            shape = RoundedCornerShape(20.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                focusedBorderColor = MaterialTheme.colorScheme.outline,
                unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(62.dp)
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
                placeholder = {
                    Text("Branch")
                },
                leadingIcon = {
                    Icon(Icons.Outlined.AccountCircle, null)
                },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = branchExpanded)
                },
                singleLine = true,
                shape = RoundedCornerShape(20.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                    focusedBorderColor = MaterialTheme.colorScheme.outline,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                ),
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
                    .height(62.dp)
            )

            ExposedDropdownMenu(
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
                placeholder = {
                    Text("Semester")
                },
                leadingIcon = {
                    Icon(Icons.Outlined.CalendarMonth, null)
                },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = semesterExpanded)
                },
                singleLine = true,
                shape = RoundedCornerShape(20.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                    focusedBorderColor = MaterialTheme.colorScheme.outline,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                ),
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
                    .height(62.dp)
            )

            ExposedDropdownMenu(
                expanded = semesterExpanded,
                onDismissRequest = {
                    semesterExpanded = false
                }
            ) {
                semesters.forEach {
                    DropdownMenuItem(
                        text = { Text(it) },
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
            placeholder = {
                Text("Roll Number")
            },
            leadingIcon = {
                Icon(Icons.Outlined.Badge, null)
            },
            singleLine = true,
            shape = RoundedCornerShape(20.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                focusedBorderColor = MaterialTheme.colorScheme.outline,
                unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(62.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            enabled = !isRegistering,
            onClick = {

                // -----------------------------
                // CHECK EMPTY FIELDS
                // -----------------------------
                if (
                    name.isBlank() ||
                    email.isBlank() ||
                    password.isBlank() ||
                    branch.isBlank() ||
                    semester.isBlank() ||
                    rollNo.isBlank()
                ) {

                    Toast.makeText(
                        context,
                        "Please fill all fields.",
                        Toast.LENGTH_SHORT
                    ).show()

                    return@Button
                }

                // -----------------------------
                // START LOADING
                // -----------------------------
                isRegistering = true

                // -----------------------------
                // CREATE FIREBASE ACCOUNT
                // -----------------------------
                auth.createUserWithEmailAndPassword(
                    email.trim(),
                    password
                ).addOnCompleteListener { task ->

                    if (task.isSuccessful) {

                        val uid = auth.currentUser!!.uid

                        // -----------------------------
                        // SEND VERIFICATION EMAIL
                        // -----------------------------
                        auth.currentUser?.sendEmailVerification()
                            ?.addOnFailureListener {

                                Toast.makeText(
                                    context,
                                    it.message
                                        ?: "Failed to send verification email.",
                                    Toast.LENGTH_LONG
                                ).show()

                            }

                        // -----------------------------
                        // CALCULATE YEAR
                        // -----------------------------
                        val year = when (semester.toInt()) {

                            1, 2 -> "1"

                            3, 4 -> "2"

                            5, 6 -> "3"

                            7, 8 -> "4"

                            else -> "1"
                        }

                        // -----------------------------
                        // USER DATA
                        // -----------------------------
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

                        // -----------------------------
                        // SAVE USER TO FIRESTORE
                        // -----------------------------
                        db.collection("users")
                            .document(uid)
                            .set(user)
                            .addOnSuccessListener {

                                // Stop loading
                                isRegistering = false

                                // Show verification dialog
                                registeredEmail = email
                                showVerifyDialog = true

                            }
                            .addOnFailureListener {

                                // Stop loading
                                isRegistering = false

                                Toast.makeText(
                                    context,
                                    "User created but data not saved",
                                    Toast.LENGTH_LONG
                                ).show()

                            }

                    } else {

                        // -----------------------------
                        // REGISTRATION FAILED
                        // -----------------------------
                        isRegistering = false

                        Toast.makeText(
                            context,
                            task.exception?.message
                                ?: "Registration Failed",
                            Toast.LENGTH_LONG
                        ).show()

                    }

                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            // -----------------------------
            // BUTTON CONTENT
            // -----------------------------
            if (isRegistering) {

                CircularProgressIndicator(
                    modifier = Modifier.size(22.dp),
                    strokeWidth = 2.dp,
                    color = MaterialTheme.colorScheme.onPrimary
                )

            } else {

                Text("Create Account")

            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        TextButton(
            onClick = onBackToLogin
        ) {
            Text("Already have an account? Login")
        }

    }
    if (showVerifyDialog) {

        AlertDialog(

            onDismissRequest = {},

            title = {

                Text(
                    text = "Verify Your Email",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )

            },

            text = {

                Column {

                    Text(
                        text = "We've sent a verification link to:",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Medium
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = registeredEmail,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = buildAnnotatedString {

                            append("Open your email app and check your ")

                            withStyle(
                                SpanStyle(
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                            ) {
                                append("Spam folder")
                            }

                            append(
                                " for the CampyX verification email. " +
                                        "Tap the verification link to verify your account."
                            )

                        },
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                }

            },

            confirmButton = {

                Button(

                    onClick = {

                        emailAppOpened = true

                        try {

                            val intent = Intent(
                                Intent.ACTION_MAIN
                            ).apply {

                                addCategory(Intent.CATEGORY_APP_EMAIL)

                                addFlags(
                                    Intent.FLAG_ACTIVITY_NEW_TASK
                                )

                            }

                            context.startActivity(intent)

                        } catch (e: Exception) {

                            try {

                                val intent = Intent(
                                    Intent.ACTION_VIEW
                                ).apply {

                                    data = android.net.Uri.parse("mailto:")

                                }

                                context.startActivity(intent)

                            } catch (e: Exception) {

                                Toast.makeText(
                                    context,
                                    "No email app found.",
                                    Toast.LENGTH_SHORT
                                ).show()

                            }

                        }

                    },

                    shape = RoundedCornerShape(18.dp),

                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )

                ) {

                    Text(
                        text = "📧 Open Email App",
                        fontWeight = FontWeight.Bold
                    )

                }

            }

        )

    }

}