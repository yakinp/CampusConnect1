package com.campusconnect.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

import com.campusconnect.app.screens.LoginScreen
import com.campusconnect.app.screens.SplashScreen

import com.campusconnect.app.navigation.AppNavigation
import kotlinx.coroutines.delay
import androidx.compose.runtime.LaunchedEffect

import androidx.compose.runtime.LaunchedEffect
import android.util.Log
import com.campusconnect.app.utils.CloudFunctions

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            var showSplash by remember { mutableStateOf(true) }

            LaunchedEffect(Unit) {
                kotlinx.coroutines.delay(2500)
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
