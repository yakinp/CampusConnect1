package com.campusconnect.app.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.filled.Person
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.campusconnect.app.components.ComingSoonDialog

data class AdminItem(
    val title: String,
    val icon: ImageVector
)

@Composable
fun AdminDashboardScreen(
    onUploadNotes: () -> Unit,
    onProfile: () -> Unit,
    onLogout: () -> Unit,
    onUploadTimetable: () -> Unit,
    onAnnouncements: () -> Unit,
    onCampusNews: () -> Unit
) {

    var showComingSoon by remember { mutableStateOf(false) }

    var featureName by remember { mutableStateOf("") }

    val adminItems = listOf(

        AdminItem("Notes Management", Icons.Default.LibraryBooks),
        AdminItem("Upload News", Icons.Default.Article),
        AdminItem("Upload Timetable", Icons.Default.Schedule),
        AdminItem("Announcements", Icons.Default.Campaign),
        AdminItem("Events", Icons.Default.Event),
        AdminItem("Profile", Icons.Default.Person),
        AdminItem("Settings", Icons.Default.Settings),
        AdminItem("Logout", Icons.Default.Logout)

    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Admin Dashboard",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(adminItems) { item ->

                AdminCard(
                    item = item,
                    onClick = {

                        when (item.title) {


                            "Notes Management" -> {
                                onUploadNotes()
                            }

                            "Upload Timetable" -> {

                                onUploadTimetable()

                            }

                            "Announcements" -> {
                                onAnnouncements()
                            }

                            "Profile" -> {
                                onProfile()
                            }

                            "Logout" -> {
                                onLogout()
                            }

                            "Upload News" -> {
                                onCampusNews()
                            }

                            "Events" -> {

                                featureName = "Events"
                                showComingSoon = true

                            }

                            "Settings" -> {

                                featureName = "Settings"
                                showComingSoon = true

                            }

                        }

                    }
                )

            }

        }

    }
    ComingSoonDialog(

        showDialog = showComingSoon,

        featureName = featureName,

        onDismiss = {

            showComingSoon = false

        }

    )

}
@Composable
fun AdminCard(
    item: AdminItem,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        ),
        onClick = onClick
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),

            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center

        ) {

            Icon(
                imageVector = item.icon,
                contentDescription = item.title,
                modifier = Modifier.size(40.dp),
                tint = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = item.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

        }

    }

}