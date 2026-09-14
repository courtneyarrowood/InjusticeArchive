package com.example.injusticearchive.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Matches the palette already established in HomeScreen.kt / ScheduleScreen.kt,
// so the whole app reads as one consistent dark theme instead of separate
// hand-hardcoded ones per screen.
private val AppDarkColorScheme = darkColorScheme(
    primary = Color(0xFFB388FF),
    onPrimary = Color(0xFF1A1A1A),
    secondary = Color(0xFF64B5F6),
    onSecondary = Color(0xFF1A1A1A),
    tertiary = Color(0xFFFFD54F),
    onTertiary = Color(0xFF1A1A1A),
    background = Color(0xFF0A0A12),
    onBackground = Color.White,
    surface = Color(0xFF15151F),
    onSurface = Color.White,
    surfaceVariant = Color(0xFF15151F),
    onSurfaceVariant = Color(0xFFC7C7D1),
)

// Always dark, regardless of the device's system theme setting -- no
// system-theme or dynamic-color (Material You) logic, since neither applies
// once the whole app is meant to stay dark unconditionally.
@Composable
fun InjusticeArchiveTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AppDarkColorScheme,
        typography = Typography,
        content = content
    )
}