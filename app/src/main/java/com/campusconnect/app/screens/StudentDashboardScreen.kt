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
import androidx.compose.ui.tooling.preview.Preview
import com.campusconnect.app.screens.StudentSubjectsScreen
import androidx.compose.material3.MaterialTheme

@Composable
fun StudentDashboardScreen(

    onLogout: () -> Unit,

    onOpenSubject: (String, String, String) -> Unit,

    onOpenTimetable: () -> Unit,

    onOpenMarketplace: () -> Unit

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

        containerColor = MaterialTheme.colorScheme.background,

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

                                "Notes" -> {
                                    selectedTab = 1
                                }

                                "Marketplace" -> {
                                    onOpenMarketplace()
                                }

                                "Lost & Found" -> {
                                    selectedTab = 4
                                }

                                "Timetable" -> {
                                    onOpenTimetable()
                                }

                                else -> {
                                    // Coming soon
                                }
                            }
                        }

                    )

                }

                1 -> {

                    StudentSubjectsScreen(

                        onSubjectClick = { subject, branch, semester ->

                            onOpenSubject(
                                subject,
                                branch,
                                semester
                            )

                        }

                    )
                }

                2 -> {

                    onOpenMarketplace()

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