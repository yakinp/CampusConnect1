package com.campusconnect.app.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

@Composable
fun CheckRoleScreen(

    onStudent: () -> Unit,

    onAdmin: () -> Unit,

    onSuperAdmin: () -> Unit,

    onLogin: () -> Unit

) {

    LaunchedEffect(Unit) {

        val uid = FirebaseAuth.getInstance().currentUser?.uid

        if (uid == null) {

            onLogin()

            return@LaunchedEffect

        }

        FirebaseFirestore.getInstance()

            .collection("users")

            .document(uid)

            .get()

            .addOnSuccessListener {

                when (it.getString("role")) {

                    "student" -> onStudent()

                    "admin" -> onAdmin()

                    "super_admin" -> onSuperAdmin()

                    else -> onLogin()

                }

            }

            .addOnFailureListener {

                onLogin()

            }

    }

}