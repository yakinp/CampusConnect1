package com.campusconnect.app.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.campusconnect.app.components.BottomBar
import com.campusconnect.app.components.SuperAdminHomeContent

@Composable
fun SuperAdminDashboardScreen(
    onLogout: () -> Unit
) {

    var selectedTab by remember {
        mutableStateOf(0)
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
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {

            when (selectedTab) {

                0 -> {

                    SuperAdminHomeContent()

                }

                1 -> {

                    UploadNotesScreen(
                        branch = "CSE",
                        semester = "3",
                        subject = "OOP"
                    )

                }

                2 -> {

                    ComingSoonScreen("Marketplace")

                }

                3 -> {

                    SuperAdminProfileScreen(
                        onLogout = onLogout
                    )

                }

            }

        }

    }

}