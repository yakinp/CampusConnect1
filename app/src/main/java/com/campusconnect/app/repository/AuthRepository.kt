package com.campusconnect.app.repository

import com.google.firebase.auth.FirebaseAuth

class AuthRepository {

    private val auth = FirebaseAuth.getInstance()

    fun login(
        email: String,
        password: String,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {

        auth.signInWithEmailAndPassword(email, password)

            .addOnSuccessListener {

                onSuccess()

            }

            .addOnFailureListener {

                onFailure(it.message ?: "Login Failed")

            }

    }

    fun register(
        email: String,
        password: String,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {

        auth.createUserWithEmailAndPassword(email, password)

            .addOnSuccessListener {

                onSuccess()

            }

            .addOnFailureListener {

                onFailure(it.message ?: "Registration Failed")

            }

    }

}