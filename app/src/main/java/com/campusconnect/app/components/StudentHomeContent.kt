package com.campusconnect.app.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.filled.Search
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

data class StudentDashboardItem(
    val title: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)
@Composable
fun StudentHomeContent(
    greeting: String,
    onMenuClick: (String) -> Unit
){

    val menu = listOf(

        StudentDashboardItem("Notes", Icons.Default.Description),

        StudentDashboardItem("Timetable", Icons.Default.DateRange),

        StudentDashboardItem("Marketplace", Icons.Default.Store),

        StudentDashboardItem("Events", Icons.Default.Event),

        StudentDashboardItem("Rent", Icons.Default.Home),

        StudentDashboardItem("Notices", Icons.Default.Notifications),

        StudentDashboardItem("Lost & Found", Icons.Default.Search)

    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        Text(
            text = greeting,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Welcome back to CampusConnect 👋",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(16.dp))
        Card(
            modifier = Modifier.fillMaxWidth()
        )
        {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    "📢 Latest Announcement",
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    "Mid Semester Examination starts from next month."
                )

            }

        }

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "Quick Access",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.height(620.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)

        )

        {

            items(menu) { item ->

                HomeCard(
                    title = item.title,
                    icon = item.icon,
                    onClick = {
                        onMenuClick(item.title)
                    }
                )

            }

        }
        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "📰 Campus News",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "OFFICIAL • Campus Office",
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "🎉 Cultural Fest 'Rhapsody' Announced",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Get ready for 3 days of music, dance and technical events. Registrations open next week."
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "OFFICIAL • Training & Placement Cell",
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "💼 TCS Campus Drive Registration Open",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Eligible students can register before 25 July through the placement portal."
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

    }

}