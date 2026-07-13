package com.campusconnect.app.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.campusconnect.app.components.BottomBar
import com.campusconnect.app.components.StudentHomeContent
import java.util.Calendar
import androidx.compose.foundation.layout.Box
@Composable
fun StudentDashboardScreen(
    onLogout: () -> Unit
) {

    var selectedTab by remember {
        mutableStateOf(0)
    }

    val greeting = when (Calendar.getInstance().get(Calendar.HOUR_OF_DAY)) {
        in 5..11 -> "🌅 Good Morning"
        in 12..16 -> "☀️ Good Afternoon"
        else -> "🌙 Good Evening"
    }

    Scaffold(

        bottomBar = {

            BottomBar(
                selected = selectedTab,
                onItemSelected = {
                    selectedTab = it
                }
            )

        }

    ) { innerPadding ->

        Box(
            modifier = Modifier.padding(innerPadding)
        ) {

            when (selectedTab) {

                0 -> {

                    StudentHomeContent(
                        greeting = greeting,
                        onMenuClick = { menu ->

                            when (menu) {

                                "Lost & Found" -> {
                                    selectedTab = 5
                                }

                                else -> {
                                    // We'll connect Notes, Marketplace, etc. later
                                }

                            }

                        }
                    )

                }

                1 -> {

                    NotesScreen()

                }

                2 -> {

                    ComingSoonScreen("Marketplace")

                }


                3 -> {

                    ProfileScreen(
                        onLogout = onLogout
                    )

                }
                4 -> {
                    LostFoundScreen()
                }

            }

        }

    }
}