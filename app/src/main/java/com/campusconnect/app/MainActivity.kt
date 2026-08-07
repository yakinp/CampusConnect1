package com.campusconnect.app

import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.campusconnect.app.navigation.AppNavigation
import com.campusconnect.app.screens.SplashScreen
import com.campusconnect.app.theme.CampusConnectTheme
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Prevent white flash before Compose loads
        window.setBackgroundDrawable(
            ColorDrawable(Color.parseColor("#0B0D12"))
        )

        // Draw behind system bars
        WindowCompat.setDecorFitsSystemWindows(window, false)

        // Transparent system bars
        window.statusBarColor = Color.TRANSPARENT

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            window.navigationBarColor = Color.TRANSPARENT
        }

        WindowInsetsControllerCompat(window, window.decorView).apply {
            isAppearanceLightStatusBars = false
            isAppearanceLightNavigationBars = false
        }

        setContent {

            CampusConnectTheme {

                var showSplash by remember {
                    mutableStateOf(true)
                }

                var startDestination by remember {
                    mutableStateOf("login")
                }

                LaunchedEffect(Unit) {

                    val startTime = System.currentTimeMillis()

                    fun finishSplash(destination: String) {

                        val elapsed = System.currentTimeMillis() - startTime
                        val remaining = 2500L - elapsed

                        if (remaining > 0) {
                            window.decorView.postDelayed({
                                startDestination = destination
                                showSplash = false
                            }, remaining)
                        } else {
                            startDestination = destination
                            showSplash = false
                        }
                    }

                    val uid = FirebaseAuth.getInstance().currentUser?.uid

                    if (uid == null) {

                        finishSplash("login")

                    } else {

                        FirebaseFirestore.getInstance()
                            .collection("users")
                            .document(uid)
                            .get()
                            .addOnSuccessListener { document ->

                                val destination = when (document.getString("role")) {
                                    "student" -> "student_dashboard"
                                    "admin" -> "admin_dashboard"
                                    "super_admin" -> "super_admin_dashboard"
                                    else -> "login"
                                }

                                finishSplash(destination)

                            }
                            .addOnFailureListener {

                                finishSplash("login")

                            }

                    }

                }

                if (showSplash) {

                    SplashScreen()

                } else {

                    AppNavigation(
                        startDestination = startDestination
                    )

                }

            }

        }

    }

}