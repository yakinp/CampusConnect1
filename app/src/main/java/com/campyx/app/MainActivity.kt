package com.campyx.app

import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.campyx.app.navigation.AppNavigation
import com.campyx.app.screens.SplashScreen
import com.campyx.app.theme.CampusConnectTheme
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import com.google.android.play.core.appupdate.AppUpdateManager
import com.google.android.play.core.appupdate.AppUpdateManagerFactory
import com.google.android.play.core.install.InstallStateUpdatedListener
import com.google.android.play.core.install.model.InstallStatus
import com.google.android.play.core.install.model.UpdateAvailability
import com.google.android.play.core.install.model.AppUpdateType
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.TextButton
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.material3.Text

class MainActivity : ComponentActivity() {
    private var updateDownloaded = false
    private lateinit var appUpdateManager: AppUpdateManager

    private val installStateUpdatedListener =
        InstallStateUpdatedListener { state ->

            if (state.installStatus() == InstallStatus.DOWNLOADED) {

                runOnUiThread {

                    updateReady = true

                }

            }
        }

    private fun installDownloadedUpdate() {

        appUpdateManager.completeUpdate()

    }
    private var updateReady by mutableStateOf(false)

    private fun checkForAppUpdate() {

        appUpdateManager.appUpdateInfo
            .addOnSuccessListener { appUpdateInfo ->

                if (
                    appUpdateInfo.updateAvailability() ==
                    UpdateAvailability.UPDATE_AVAILABLE
                    &&
                    appUpdateInfo.isUpdateTypeAllowed(
                        AppUpdateType.FLEXIBLE
                    )
                ) {

                    appUpdateManager.startUpdateFlowForResult(
                        appUpdateInfo,
                        AppUpdateType.FLEXIBLE,
                        this,
                        1001
                    )
                }
            }
    }

    private val notificationPermissionLauncher =
        registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { isGranted ->

            if (isGranted) {
                // Notifications allowed
            } else {
                // Notifications denied
            }

        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        appUpdateManager =
            AppUpdateManagerFactory.create(this)

        appUpdateManager.registerListener(
            installStateUpdatedListener
        )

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
                var updateReady by remember {
                    mutableStateOf(false)
                }

                var showSplash by remember {
                    mutableStateOf(true)
                }

                var startDestination by remember {
                    mutableStateOf("login")
                }

                if (updateReady) {

                    AlertDialog(
                        onDismissRequest = {
                            updateReady = false
                        },

                        title = {
                            Text(
                                text = "Update Ready 🎉",
                                fontWeight = FontWeight.Bold
                            )
                        },

                        text = {
                            Text(
                                text = "The latest version of CampyX has been downloaded. Restart the app to install the update."
                            )
                        },

                        confirmButton = {

                            Button(
                                onClick = {

                                    updateReady = false

                                    appUpdateManager.completeUpdate()

                                }
                            ) {
                                Text("Restart Now")
                            }

                        },

                        dismissButton = {

                            TextButton(
                                onClick = {
                                    updateReady = false
                                }
                            ) {
                                Text("Later")
                            }

                        }
                    )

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

                    val auth = FirebaseAuth.getInstance()
                    val user = auth.currentUser

                    if (user == null) {

                        finishSplash("login")

                    } else {

                        user.reload().addOnCompleteListener {

                            val refreshedUser = auth.currentUser

                            if (refreshedUser == null || !refreshedUser.isEmailVerified) {

                                auth.signOut()
                                finishSplash("login")

                            } else {

                                val uid = refreshedUser.uid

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

                                        auth.signOut()
                                        finishSplash("login")

                                    }
                            }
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
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {

                LaunchedEffect(Unit) {

                    if (
                        ContextCompat.checkSelfPermission(
                            this@MainActivity,
                            Manifest.permission.POST_NOTIFICATIONS
                        ) != PackageManager.PERMISSION_GRANTED
                    ) {

                        notificationPermissionLauncher.launch(
                            Manifest.permission.POST_NOTIFICATIONS
                        )

                    }

                }

            }

        }


        checkForAppUpdate()
    }


    }