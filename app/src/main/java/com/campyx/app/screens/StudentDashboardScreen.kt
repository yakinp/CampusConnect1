package com.campyx.app.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.campyx.app.components.BottomBar
import com.campyx.app.components.StudentHomeContent
import java.util.Calendar

@Composable
fun StudentDashboardScreen(

    onLogout: () -> Unit,

    onOpenSubject: (String, String, String) -> Unit,

    onOpenTimetable: () -> Unit,

    onOpenMarketplace: () -> Unit

) {

    // =========================================================
    // SELECTED BOTTOM TAB
    // =========================================================

    var selectedTab by remember {
        mutableStateOf(0)
    }


    // =========================================================
    // ANDROID BACK BUTTON
    // =========================================================
    // If user is inside Notes, Profile or Lost & Found,
    // pressing the phone's Back button returns to Home
    // instead of closing the app.
    //
    // If already on Home, BackHandler is disabled and
    // Android handles the back button normally.
    // =========================================================

    BackHandler(
        enabled = selectedTab != 0
    ) {

        selectedTab = 0

    }


    // =========================================================
    // GREETING
    // =========================================================

    val greeting = when (
        Calendar.getInstance()
            .get(Calendar.HOUR_OF_DAY)
    ) {

        in 5..11 -> {

            "🌅 Good Morning"

        }

        in 12..16 -> {

            "☀️ Good Afternoon"

        }

        else -> {

            "🌙 Good Evening"

        }

    }


    // =========================================================
    // MAIN SCAFFOLD
    // =========================================================

    Scaffold(

        containerColor =
            MaterialTheme.colorScheme.background,

        bottomBar = {

            BottomBar(

                selected = selectedTab,

                onItemSelected = {

                    selectedTab = it

                }

            )

        }

    ) { innerPadding ->


        // =====================================================
        // CONTENT
        // =====================================================

        Box(

            modifier =
                Modifier.padding(innerPadding)

        ) {

            when (selectedTab) {


                // =================================================
                // HOME
                // =================================================

                0 -> {

                    StudentHomeContent(

                        greeting = greeting,

                        onMenuClick = { menu ->

                            when (menu) {


                                // ---------------------------------
                                // NOTES
                                // ---------------------------------

                                "Notes" -> {

                                    selectedTab = 1

                                }


                                // ---------------------------------
                                // MARKETPLACE
                                // ---------------------------------

                                "Marketplace" -> {

                                    onOpenMarketplace()

                                }


                                // ---------------------------------
                                // LOST & FOUND
                                // ---------------------------------

                                "Lost & Found" -> {

                                    selectedTab = 4

                                }


                                // ---------------------------------
                                // TIMETABLE
                                // ---------------------------------

                                "Timetable" -> {

                                    onOpenTimetable()

                                }


                                // ---------------------------------
                                // OTHER FEATURES
                                // ---------------------------------

                                else -> {

                                    // Coming soon

                                }

                            }

                        }

                    )

                }


                // =================================================
                // NOTES
                // =================================================

                1 -> {

                    StudentSubjectsScreen(

                        onSubjectClick = {

                                subject,
                                branch,
                                semester ->

                            onOpenSubject(

                                subject,

                                branch,

                                semester

                            )

                        }

                    )

                }


                // =================================================
                // MARKETPLACE
                // =================================================

                2 -> {

                    /*
                     * Marketplace is handled through your
                     * existing navigation.
                     *
                     * Do not change this because your current
                     * Marketplace back navigation is already
                     * working correctly.
                     */

                    onOpenMarketplace()

                }


                // =================================================
                // PROFILE
                // =================================================

                3 -> {

                    ProfileScreen(

                        onLogout =
                            onLogout

                    )

                }


                // =================================================
                // LOST & FOUND
                // =================================================

                4 -> {

                    LostFoundScreen()

                }

            }

        }

    }

}