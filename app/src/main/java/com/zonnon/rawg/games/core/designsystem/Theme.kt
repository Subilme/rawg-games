package com.zonnon.rawg.games.core.designsystem

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val NightScheme = darkColorScheme(
    primary = Color(0xFFB6F36B),
    onPrimary = Color(0xFF17220B),
    secondary = Color(0xFF9CD9CE),
    background = Color(0xFF0B0D10),
    surface = Color(0xFF15191E),
    surfaceVariant = Color(0xFF20262D),
    onBackground = Color(0xFFF2F4F5),
    onSurface = Color(0xFFF2F4F5),
    onSurfaceVariant = Color(0xFFADB6BF),
)

@Composable
fun RawgGamesTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = NightScheme,
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}