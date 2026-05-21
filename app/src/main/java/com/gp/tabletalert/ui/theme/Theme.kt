package com.gp.tabletalert.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = Blue40,
    onPrimary = NeutralGrey95,
    primaryContainer = Blue90,
    onPrimaryContainer = Blue10,

    secondary = Teal40,
    onSecondary = NeutralGrey95,
    secondaryContainer = Teal90,
    onSecondaryContainer = Teal10,

    tertiary = Lavender40,
    onTertiary = NeutralGrey95,
    tertiaryContainer = Lavender90,
    onTertiaryContainer = Blue10,

    error = ErrorRed,
    errorContainer = ErrorRedContainer,
    onError = NeutralGrey95,
    onErrorContainer = Blue10,

    background = NeutralGrey95,
    onBackground = NeutralGrey10,
    surface = NeutralGrey95,
    onSurface = NeutralGrey10,
    surfaceVariant = Blue90,
    onSurfaceVariant = NeutralGrey30,
    outline = NeutralGrey60
)

private val DarkColorScheme = darkColorScheme(
    primary = Blue80,
    onPrimary = Blue10,
    primaryContainer = Blue40,
    onPrimaryContainer = Blue90,

    secondary = Teal80,
    onSecondary = Teal10,
    secondaryContainer = Teal40,
    onSecondaryContainer = Teal90,

    tertiary = Lavender80,
    onTertiary = Blue10,
    tertiaryContainer = Lavender40,
    onTertiaryContainer = Lavender90,

    error = ErrorRedContainer,
    errorContainer = ErrorRed,
    onError = Blue10,
    onErrorContainer = ErrorRedContainer,

    background = NeutralGrey10,
    onBackground = NeutralGrey90,
    surface = NeutralGrey10,
    onSurface = NeutralGrey90,
    surfaceVariant = Blue10,
    onSurfaceVariant = Blue80,
    outline = NeutralGrey60
)

@Composable
fun MediCareTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = MediCareTypography,
        content = content
    )
}
