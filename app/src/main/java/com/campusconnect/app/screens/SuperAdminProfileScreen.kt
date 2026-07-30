package com.campusconnect.app.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun SuperAdminProfileScreen(
    onLogout: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Super Admin Profile",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(30.dp))

        Text("👤 Name : Super Admin")

        Text("📧 Email : superadmin@gmail.com")

        Text("🛡 Role : Super Admin")

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = onLogout
        ) {

            Text("Logout")

        }

    }

}