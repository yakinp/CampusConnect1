package com.campusconnect.app.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.campusconnect.app.components.ComingSoonDialog

data class SuperAdminItem(
    val title: String,
    val icon: ImageVector
)

@Composable
fun SuperAdminHomeContent() {

    var showComingSoon by remember {
        mutableStateOf(false)
    }

    var featureName by remember {
        mutableStateOf("")
    }

    val menu = listOf(
        SuperAdminItem("Create Admin", Icons.Default.PersonAdd),
        SuperAdminItem("Manage Admins", Icons.Default.AdminPanelSettings),
        SuperAdminItem("Departments", Icons.Default.School),
        SuperAdminItem("Users", Icons.Default.Groups),
        SuperAdminItem("Analytics", Icons.Default.Analytics),
        SuperAdminItem("Settings", Icons.Default.Settings)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Super Admin Dashboard",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(menu) { item ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                    onClick = {

                        featureName = item.title
                        showComingSoon = true

                    }
                ) {

                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {

                        Icon(
                            imageVector = item.icon,
                            contentDescription = item.title
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = item.title,
                            fontWeight = FontWeight.Bold
                        )

                    }

                }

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