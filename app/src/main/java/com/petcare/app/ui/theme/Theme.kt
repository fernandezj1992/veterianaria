package com.petcare.app.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val LightColorScheme = lightColorScheme(
    primary = Teal40,
    onPrimary = Grey99,
    primaryContainer = Teal80,
    onPrimaryContainer = Teal20,
    secondary = Amber40,
    onSecondary = Grey10,
    secondaryContainer = Amber80,
    onSecondaryContainer = Grey10,
    tertiary = Blue40,
    onTertiary = Grey99,
    tertiaryContainer = Blue80,
    onTertiaryContainer = Grey10,
    error = Red40,
    onError = Grey99,
    errorContainer = Red80,
    onErrorContainer = Grey10,
    background = Grey99,
    onBackground = Grey10,
    surface = Grey99,
    onSurface = Grey10,
    surfaceVariant = Grey95,
    onSurfaceVariant = Grey20,
    outline = Grey80
)

private val DarkColorScheme = darkColorScheme(
    primary = Teal60,
    onPrimary = Grey10,
    primaryContainer = Teal20,
    onPrimaryContainer = Teal80,
    secondary = Amber80,
    onSecondary = Grey10,
    secondaryContainer = Amber40,
    onSecondaryContainer = Grey99,
    tertiary = Blue80,
    onTertiary = Grey10,
    tertiaryContainer = Blue40,
    onTertiaryContainer = Grey99,
    error = Red80,
    onError = Grey10,
    errorContainer = Red40,
    onErrorContainer = Grey99,
    background = Grey10,
    onBackground = Grey99,
    surface = Grey10,
    onSurface = Grey99,
    surfaceVariant = Grey20,
    onSurfaceVariant = Grey90,
    outline = Grey80
)

@Composable
fun PetCareTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
