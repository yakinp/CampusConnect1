package com.campusconnect.app

import android.util.Log
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

class MyFirebaseMessagingService : FirebaseMessagingService() {

    override fun onNewToken(token: String) {
        super.onNewToken(token)

        Log.d("FCM_TOKEN", token)

        val user = com.google.firebase.auth.FirebaseAuth
            .getInstance()
            .currentUser

        if (user != null) {

            com.google.firebase.firestore.FirebaseFirestore
                .getInstance()
                .collection("users")
                .document(user.uid)
                .update("fcmToken", token)

        }
    }

    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)

        Log.d(
            "FCM_MESSAGE",
            "Message received: ${message.notification?.title}"
        )
    }
}