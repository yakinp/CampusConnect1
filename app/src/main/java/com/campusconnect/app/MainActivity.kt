package com.campusconnect.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.campusconnect.app.navigation.AppNavigation
import com.campusconnect.app.screens.SplashScreen
import com.campusconnect.app.theme.CampusConnectTheme
import kotlinx.coroutines.delay
import android.os.Build
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Draw behind the status bar
        WindowCompat.setDecorFitsSystemWindows(window, false)

        // Transparent status bar
        window.statusBarColor = android.graphics.Color.TRANSPARENT

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            window.navigationBarColor = android.graphics.Color.TRANSPARENT
        }

        WindowInsetsControllerCompat(window, window.decorView).apply {
            isAppearanceLightStatusBars = false   // White status bar icons
            isAppearanceLightNavigationBars = false
        }

        setContent {

            CampusConnectTheme {

                var showSplash by remember { mutableStateOf(true) }

                LaunchedEffect(Unit) {
                    delay(2500)
                    showSplash = false
                }

                if (showSplash) {
                    SplashScreen()
                } else {
                    AppNavigation()
                }
            }
        }
    }
}