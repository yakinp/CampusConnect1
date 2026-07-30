package com.campusconnect.app.utils

import android.content.Context
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.campusconnect.app.R

object GoogleSignInHelper {

    fun getClient(context: Context): GoogleSignInClient {

        val options = GoogleSignInOptions.Builder(
            GoogleSignInOptions.DEFAULT_SIGN_IN
        )
            .requestIdToken(
                "616913436217-dhb9vuda6pelj5k0ofkof3btmh35mfre.apps.googleusercontent.com"
            )
            .requestEmail()
            .build()

        return com.google.android.gms.auth.api.signin.GoogleSignIn.getClient(
            context,
            options
        )
    }

}