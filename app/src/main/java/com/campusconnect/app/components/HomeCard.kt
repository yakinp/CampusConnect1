package com.campusconnect.app.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.campusconnect.app.theme.*

@Composable
fun HomeCard(
    title: String,
    icon: ImageVector,
    onClick: () -> Unit
) {

    val accentColor = when (title) {
        "Notes" -> NotesBlue
        "Timetable" -> TimetableOrange
        "Marketplace" -> MarketGreen
        "Events" -> EventsPurple
        "Rent" -> RentTeal
        "Notices" -> NoticeRed
        "Lost & Found" -> LostYellow
        else -> MaterialTheme.colorScheme.primary
    }

    val subtitle = when (title) {
        "Notes" -> "Study Material"
        "Timetable" -> "Today's Classes"
        "Marketplace" -> "Buy & Sell"
        "Events" -> "Campus Events"
        "Rent" -> "Rooms Nearby"
        "Notices" -> "Latest Updates"
        "Lost & Found" -> "Find Items"
        else -> ""
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(135.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(
            containerColor = Card
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 5.dp
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .border(
                    1.dp,
                    Border.copy(alpha = 0.18f),
                    RoundedCornerShape(28.dp)
                )
                .padding(18.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {

            Box(
                modifier = Modifier
                    .size(52.dp)
                    .background(
                        accentColor.copy(alpha = 0.16f),
                        RoundedCornerShape(16.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = accentColor,
                    modifier = Modifier.size(26.dp)
                )

            }

            Column {

                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = White,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = Gray
                )

            }

        }

    }

}