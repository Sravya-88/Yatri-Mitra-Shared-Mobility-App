package com.example.yatrimitrasharedmobilityapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = PremiumGold,
    secondary = AmberAccent,
    tertiary = CharcoalGray,
    background = MidnightBlack,
    surface = CharcoalGray,
    onPrimary = MidnightBlack,
    onSecondary = MidnightBlack,
    onTertiary = SoftWhite,
    onBackground = SoftWhite,
    onSurface = SoftWhite
)

private val LightColorScheme = lightColorScheme(
    primary = MidnightBlack,
    secondary = CharcoalGray,
    tertiary = PremiumGold,
    background = SoftWhite,
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = MidnightBlack,
    onBackground = MidnightBlack,
    onSurface = MidnightBlack
)

@Composable
fun YatriMitraSharedMobilityAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
