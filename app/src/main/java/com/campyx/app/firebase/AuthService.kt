package com.campusconnect.app.firebase

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class AuthService {

    val auth = FirebaseAuth.getInstance()

    val firestore = FirebaseFirestore.getInstance()

}