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

data class AdminItem(
    val title: String,
    val icon: ImageVector
)

@Composable
fun AdminDashboardScreen(
    onUploadNotes: () -> Unit,
    onProfile: () -> Unit,
    onLogout: () -> Unit
) {

    val adminItems = listOf(

        AdminItem("Upload Notes", Icons.Default.Upload),
        AdminItem("Manage Notes", Icons.Default.Edit),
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

                            "Upload Notes" -> {
                                onUploadNotes()
                            }

                            "Profile" -> {
                                onProfile()
                            }

                            "Logout" -> {
                                onLogout()
                            }

                        }

                    }
                )

            }

        }

    }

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