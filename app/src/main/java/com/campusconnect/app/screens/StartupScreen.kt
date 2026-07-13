package com.campusconnect.app.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

@Composable
fun StartupScreen(
    onStudent: () -> Unit,
    onAdmin: () -> Unit,
    onSuperAdmin: () -> Unit,
    onLogin: () -> Unit
) {

    LaunchedEffect(Unit) {

        val auth = FirebaseAuth.getInstance()
        val firestore = FirebaseFirestore.getInstance()

        val user = auth.currentUser

        if (user == null) {
            onLogin()
            return@LaunchedEffect
        }

        firestore.collection("users")
            .document(user.uid)
            .get()
            .addOnSuccessListener { document ->

                if (!document.exists()) {
                    auth.signOut()
                    onLogin()
                    return@addOnSuccessListener
                }

                val role = document.getString("role")

                when (role) {

                    "student" -> {
                        onStudent()
                    }

                    "admin" -> {
                        onAdmin()
                    }

                    "super_admin" -> {
                        onSuperAdmin()
                    }

                    else -> {
                        auth.signOut()
                        onLogin()
                    }

                }

            }
            .addOnFailureListener {

                auth.signOut()
                onLogin()

            }

    }

}