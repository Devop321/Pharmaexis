package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/**
 * MEDICO Clinical Material 3 Theme
 * Professional medical color system:
 * - Deep Clinical Teal (#0D5C54) as primary
 * - Diagnostic Blue (#0284C7) as secondary
 * - Amber Gold (#F59E0B) as tertiary / PRO tier
 * - Crisp, clean, readable surfaces with gentle 20dp rounded containers
 */

private val DarkColorScheme = darkColorScheme(
    primary = MedicoPrimaryLight,
    onPrimary = Color.White,
    primaryContainer = MedicoPrimaryDark,
    onPrimaryContainer = MedicoPrimaryContainer,
    secondary = MedicoSecondary,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFF0369A1),
    onSecondaryContainer = Color(0xFFE0F2FE),
    tertiary = MedicoProGold,
    onTertiary = Color(0xFF78350F),
    tertiaryContainer = Color(0xFF92400E),
    onTertiaryContainer = MedicoProGoldContainer,
    background = MedicoBgDark,
    onBackground = MedicoTextPrimaryDark,
    surface = MedicoSurfaceDark,
    onSurface = MedicoTextPrimaryDark,
    surfaceVariant = MedicoSurfaceVariantDark,
    onSurfaceVariant = MedicoTextSecondaryDark,
    outline = Color(0xFF334155),
    outlineVariant = MedicoOutlineDark,
    error = MedicoError,
    onError = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = MedicoPrimary,
    onPrimary = Color.White,
    primaryContainer = MedicoPrimaryContainer,
    onPrimaryContainer = MedicoOnPrimaryContainer,
    secondary = MedicoSecondary,
    onSecondary = Color.White,
    secondaryContainer = MedicoSecondaryContainer,
    onSecondaryContainer = MedicoOnSecondaryContainer,
    tertiary = MedicoProGold,
    onTertiary = Color.White,
    tertiaryContainer = MedicoProGoldContainer,
    onTertiaryContainer = MedicoOnProGoldContainer,
    background = MedicoBgLight,
    onBackground = MedicoTextPrimaryLight,
    surface = MedicoSurfaceLight,
    onSurface = MedicoTextPrimaryLight,
    surfaceVariant = MedicoSurfaceVariantLight,
    onSurfaceVariant = MedicoTextSecondaryLight,
    outline = Color(0xFFCBD5E1),
    outlineVariant = MedicoOutlineLight,
    error = MedicoError,
    onError = Color.White
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colors,
        shapes = ChatBubbleShapes,
        typography = Typography,
        content = content
    )
}
