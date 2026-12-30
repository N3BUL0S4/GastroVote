package com.example.gastrovote.sanchezgarcia.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFFF8A65),
    onPrimary = Color(0xFF3E0B00),
    secondary = Color(0xFFD8B18F),
    onSecondary = Color(0xFF3D281D),
    tertiary = Color(0xFFE8B86D),
    background = Color(0xFF17120F),
    onBackground = Color(0xFFF4E7DB),
    surface = Color(0xFF201916),
    onSurface = Color(0xFFF4E7DB),
    surfaceVariant = Color(0xFF514038),
    onSurfaceVariant = Color(0xFFDCC5B0),
    secondaryContainer = Color(0xFF4A3428),
    onSecondaryContainer = Color(0xFFF3DCC8)
)

private val LightColorScheme = lightColorScheme(
    primary = GastroRojo,
    onPrimary = Color.White,
    secondary = Color(0xFF8A4F32),
    onSecondary = Color.White,
    tertiary = Color(0xFF725B32),
    background = GastroCrema,
    onBackground = Color(0xFF30231D),
    surface = Color(0xFFFFFBF7),
    onSurface = Color(0xFF30231D),
    surfaceVariant = Color(0xFFEBD8C5),
    onSurfaceVariant = Color(0xFF55463D),
    secondaryContainer = Color(0xFFF3DEC7),
    onSecondaryContainer = Color(0xFF3B261D)
)

@Composable
fun GastroVoteTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = Typography,
        content = content
    )
}