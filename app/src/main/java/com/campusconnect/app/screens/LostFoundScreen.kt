package com.campusconnect.app.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class LostFoundItem(
    val title: String,
    val location: String,
    val type: String
)

@Composable
fun LostFoundScreen() {

    val items = listOf(

        LostFoundItem(
            "🎧 Boat Earbuds",
            "Library",
            "Lost"
        ),

        LostFoundItem(
            "🪪 Student ID Card",
            "Canteen",
            "Found"
        ),

        LostFoundItem(
            "🔑 Bike Keys",
            "Parking Area",
            "Found"
        )

    )

    Scaffold(

        floatingActionButton = {

            FloatingActionButton(
                onClick = {
                    // Report Item Screen (next)
                }
            ) {

                Icon(
                    Icons.Default.Add,
                    contentDescription = null
                )

            }

        }

    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            Text(
                "Lost & Found",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn {

                items(items) { item ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 12.dp)
                    ) {

                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {

                            Text(
                                item.title,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text("📍 ${item.location}")

                            Text("Status: ${item.type}")

                        }

                    }

                }

            }

        }

    }

}