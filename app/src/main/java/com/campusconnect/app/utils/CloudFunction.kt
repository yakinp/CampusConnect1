package com.campusconnect.app.utils

import com.google.firebase.functions.FirebaseFunctions

object CloudFunctions {

    private val functions = FirebaseFunctions.getInstance()

    fun testConnection(
        onSuccess: (String) -> Unit,
        onFailure: (Exception) -> Unit
    ) {

        functions
            .getHttpsCallable("testFunction")
            .call()
            .addOnSuccessListener {

                val data = it.data as Map<*, *>

                onSuccess(data["message"].toString())

            }
            .addOnFailureListener {

                onFailure(it)

            }
    }
}