package com.campyx.app.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.LibraryBooks
import androidx.compose.material.icons.filled.Article
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.campyx.app.components.ComingSoonDialog


// =========================================================
// ADMIN ITEM
// =========================================================

data class AdminItem(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val iconColor: Color
)


// =========================================================
// ADMIN DASHBOARD
// =========================================================

@Composable
fun AdminDashboardScreen(
    onUploadNotes: () -> Unit,
    onProfile: () -> Unit,
    onLogout: () -> Unit,
    onUploadTimetable: () -> Unit,
    onAnnouncements: () -> Unit,
    onCampusNews: () -> Unit
) {

    // -----------------------------------------------------
    // STATES
    // -----------------------------------------------------

    var showComingSoon by remember {
        mutableStateOf(false)
    }

    var featureName by remember {
        mutableStateOf("")
    }


    // -----------------------------------------------------
    // ADMIN ITEMS
    // -----------------------------------------------------

    val adminItems = listOf(

        AdminItem(
            title = "Notes",
            subtitle = "Manage study material",
            icon = Icons.AutoMirrored.Filled.LibraryBooks,
            iconColor = Color(0xFF00C98B)
        ),

        AdminItem(
            title = "Campus News",
            subtitle = "Publish campus news",
            icon = Icons.Default.Article,
            iconColor = Color(0xFF00C98B)
        ),

        AdminItem(
            title = "Timetable",
            subtitle = "Manage class schedules",
            icon = Icons.Default.Schedule,
            iconColor = Color(0xFFFFB020)
        ),

        AdminItem(
            title = "Announcements",
            subtitle = "Post important updates",
            icon = Icons.Default.Campaign,
            iconColor = Color(0xFF00C98B)
        ),

        AdminItem(
            title = "Events",
            subtitle = "Campus events",
            icon = Icons.Default.Event,
            iconColor = Color(0xFF16C7B7)
        ),

        AdminItem(
            title = "Profile",
            subtitle = "Manage your profile",
            icon = Icons.Default.Person,
            iconColor = Color(0xFF00C98B)
        ),

        AdminItem(
            title = "Settings",
            subtitle = "App preferences",
            icon = Icons.Default.Settings,
            iconColor = Color(0xFFFFB020)
        ),

        AdminItem(
            title = "Logout",
            subtitle = "Sign out of CampyX",
            icon = Icons.Default.Logout,
            iconColor = Color(0xFFFF7043)
        )
    )


    // =====================================================
    // SCREEN
    // =====================================================

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                MaterialTheme.colorScheme.background
            )
            .padding(horizontal = 28.dp)
    ) {

        // -------------------------------------------------
        // TOP SPACE
        // -------------------------------------------------

        Spacer(
            modifier = Modifier.height(24.dp)
        )


        // =================================================
        // ADMIN HEADER CARD
        // =================================================

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(190.dp),

            shape = RoundedCornerShape(28.dp),

            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),

            elevation = CardDefaults.cardElevation(
                defaultElevation = 0.dp
            )
        ) {

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(22.dp)
            ) {

                // -----------------------------------------
                // MAIN HEADER CONTENT
                // -----------------------------------------

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.CenterStart)
                        .padding(end = 120.dp)
                ) {

                    Text(
                        text = "Admin Dashboard",
                        color = MaterialTheme.colorScheme.onSurface,
                        fontSize = 29.sp,
                        fontWeight = FontWeight.ExtraBold,
                        maxLines = 1
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Text(
                        text = "Manage your campus",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Medium
                    )

                    Spacer(
                        modifier = Modifier.height(20.dp)
                    )

                    // -------------------------------------
                    // ACCENT LINE
                    // -------------------------------------

                    Box(
                        modifier = Modifier
                            .width(110.dp)
                            .height(2.dp)
                            .background(
                                color = Color(0xFF00C98B),
                                shape = RoundedCornerShape(10.dp)
                            )
                    )

                    Spacer(
                        modifier = Modifier.height(14.dp)
                    )

                    Text(
                        text = "Everything you need to manage your campus.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                }


                // -----------------------------------------
                // ADMIN BADGE
                // -----------------------------------------

                Card(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = 4.dp),

                    shape = RoundedCornerShape(18.dp),

                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF00C98B).copy(
                            alpha = 0.10f
                        )
                    ),

                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 0.dp
                    )
                ) {

                    Row(
                        modifier = Modifier.padding(
                            horizontal = 14.dp,
                            vertical = 10.dp
                        ),

                        verticalAlignment =
                            Alignment.CenterVertically
                    ) {

                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Admin",

                            tint = Color(0xFF00C98B),

                            modifier = Modifier.size(21.dp)
                        )

                        Spacer(
                            modifier = Modifier.width(6.dp)
                        )

                        Text(
                            text = "Admin",

                            color = Color(0xFF00C98B),

                            fontSize = 14.sp,

                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }


        Spacer(
            modifier = Modifier.height(26.dp)
        )


        // =================================================
        // MANAGEMENT SECTION
        // =================================================

        Text(
            text = "Management Tools",

            color = MaterialTheme.colorScheme.onBackground,

            fontSize = 27.sp,

            fontWeight = FontWeight.ExtraBold
        )

        Spacer(
            modifier = Modifier.height(6.dp)
        )

        Text(
            text = "Everything you need to manage CampyX.",

            color = MaterialTheme.colorScheme.onSurfaceVariant,

            fontSize = 15.sp,

            fontWeight = FontWeight.Medium
        )

        Spacer(
            modifier = Modifier.height(18.dp)
        )


        // =================================================
        // ADMIN GRID
        // =================================================

        LazyVerticalGrid(

            columns = GridCells.Fixed(2),

            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),

            horizontalArrangement =
                Arrangement.spacedBy(20.dp),

            verticalArrangement =
                Arrangement.spacedBy(18.dp),

            contentPadding =
                PaddingValues(bottom = 24.dp)
        ) {

            items(adminItems) { item ->

                AdminCard(
                    item = item,

                    onClick = {

                        when (item.title) {

                            // ---------------------------------
                            // NOTES
                            // ---------------------------------

                            "Notes" -> {
                                onUploadNotes()
                            }


                            // ---------------------------------
                            // CAMPUS NEWS
                            // ---------------------------------

                            "Campus News" -> {
                                onCampusNews()
                            }


                            // ---------------------------------
                            // TIMETABLE
                            // ---------------------------------

                            "Timetable" -> {
                                onUploadTimetable()
                            }


                            // ---------------------------------
                            // ANNOUNCEMENTS
                            // ---------------------------------

                            "Announcements" -> {
                                onAnnouncements()
                            }


                            // ---------------------------------
                            // EVENTS
                            // ---------------------------------

                            "Events" -> {

                                featureName = "Events"

                                showComingSoon = true
                            }


                            // ---------------------------------
                            // PROFILE
                            // ---------------------------------

                            "Profile" -> {
                                onProfile()
                            }


                            // ---------------------------------
                            // SETTINGS
                            // ---------------------------------

                            "Settings" -> {

                                featureName = "Settings"

                                showComingSoon = true
                            }


                            // ---------------------------------
                            // LOGOUT
                            // ---------------------------------

                            "Logout" -> {
                                onLogout()
                            }
                        }
                    }
                )
            }
        }
    }


    // =====================================================
    // COMING SOON DIALOG
    // =====================================================

    ComingSoonDialog(

        showDialog = showComingSoon,

        featureName = featureName,

        onDismiss = {
            showComingSoon = false
        }
    )
}


// =========================================================
// ADMIN CARD
// =========================================================

@Composable
fun AdminCard(
    item: AdminItem,
    onClick: () -> Unit
) {

    Card(

        onClick = onClick,

        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp),

        shape = RoundedCornerShape(28.dp),

        colors = CardDefaults.cardColors(
            containerColor =
                MaterialTheme.colorScheme.surface
        ),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 0.dp
        )
    ) {

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),

            horizontalAlignment =
                Alignment.Start,

            verticalArrangement =
                Arrangement.SpaceBetween
        ) {


            // -------------------------------------------------
            // ICON BOX
            // -------------------------------------------------

            Box(

                modifier = Modifier
                    .size(64.dp)
                    .background(
                        color = item.iconColor.copy(
                            alpha = 0.14f
                        ),
                        shape = RoundedCornerShape(20.dp)
                    ),

                contentAlignment =
                    Alignment.Center
            ) {

                Icon(

                    imageVector = item.icon,

                    contentDescription =
                        item.title,

                    modifier =
                        Modifier.size(34.dp),

                    tint =
                        item.iconColor
                )
            }


            // -------------------------------------------------
            // CARD TEXT
            // -------------------------------------------------

            Column {

                Text(

                    text = item.title,

                    color =
                        MaterialTheme.colorScheme.onSurface,

                    fontSize = 20.sp,

                    fontWeight =
                        FontWeight.ExtraBold,

                    maxLines = 1
                )

                Spacer(
                    modifier =
                        Modifier.height(3.dp)
                )

                Text(

                    text = item.subtitle,

                    color =
                        MaterialTheme.colorScheme.onSurfaceVariant,

                    fontSize = 13.sp,

                    fontWeight =
                        FontWeight.Medium,

                    maxLines = 1
                )
            }
        }
    }
}