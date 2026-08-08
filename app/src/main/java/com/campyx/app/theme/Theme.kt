package com.campusconnect.app.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val CampusDarkColors = darkColorScheme(

    primary = PrimaryBlue,
    secondary = PurpleAccent,

    background = Background,
    surface = Surface,
    surfaceVariant = SurfaceLight,

    onPrimary = White,
    onBackground = White,
    onSurface = White,
    onSurfaceVariant = Gray,

    outline = Border

)

private val CampusLightColors = lightColorScheme(

    primary = PrimaryBlue,
    secondary = PurpleAccent,

    background = LightBackground,
    surface = LightSurface,
    surfaceVariant = LightCard,

    onPrimary = White,
    onBackground = Color.Black,
    onSurface = Color.Black,
    onSurfaceVariant = Gray,

    outline = Border

)

@Composable
fun CampusConnectTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {

    MaterialTheme(

        colorScheme = if (darkTheme)
            CampusDarkColors
        else
            CampusLightColors,

        typography = Typography,

        content = content

    )

}