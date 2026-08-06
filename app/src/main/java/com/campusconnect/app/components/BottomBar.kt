package com.campusconnect.app.components

import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Store
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.height
import com.campusconnect.app.theme.Card

data class BottomNavItem(
    val title: String,
    val icon: ImageVector
)

@Composable
fun BottomBar(
    selected: Int,
    onItemSelected: (Int) -> Unit
) {

    val items = listOf(
        BottomNavItem("Home", Icons.Default.Home),
        BottomNavItem("Notes", Icons.Default.MenuBook),
        BottomNavItem("Market", Icons.Default.Store),
        BottomNavItem("Profile", Icons.Default.Person)
    )

    Surface(
        tonalElevation = 4.dp,
        shadowElevation = 6.dp,
        color = Card,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
    ) {

        NavigationBar(

            modifier = Modifier
                .navigationBarsPadding()
                .height(72.dp),

            containerColor = Card,

            tonalElevation = 0.dp
        ) {

            items.forEachIndexed { index, item ->

                NavigationBarItem(
                    selected = selected == index,

                    onClick = {
                        onItemSelected(index)
                    },

                    alwaysShowLabel = false,

                    colors = NavigationBarItemDefaults.colors(

                        selectedIconColor = MaterialTheme.colorScheme.primary,

                        selectedTextColor = MaterialTheme.colorScheme.primary,

                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,

                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,

                        indicatorColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.22f)

                    ),

                    icon = {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = item.title
                        )
                    },

                    label = {
                        Text(
                            text = item.title,
                            style = MaterialTheme.typography.labelLarge
                        )
                    }

                )

            }

        }

    }

}