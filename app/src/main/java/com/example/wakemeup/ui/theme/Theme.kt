package com.example.wakemeup.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = Terracotta,
    onPrimary = OatCream,
    primaryContainer = Terracotta.copy(alpha = 0.28f),
    onPrimaryContainer = OatCream,
    secondary = MochaMousse,
    onSecondary = Espresso,
    secondaryContainer = MochaMousse.copy(alpha = 0.28f),
    onSecondaryContainer = OatCream,
    tertiary = MochaMousse,
    background = Espresso,
    onBackground = OatCream,
    surface = Espresso,
    onSurface = OatCream,
    surfaceVariant = MochaMousse.copy(alpha = 0.22f),
    onSurfaceVariant = OatCream.copy(alpha = 0.78f),
    error = Terracotta,
    onError = OatCream,
    errorContainer = Terracotta.copy(alpha = 0.28f),
    onErrorContainer = OatCream
)

private val LightColorScheme = lightColorScheme(
    primary = Terracotta,
    onPrimary = OatCream,
    primaryContainer = Terracotta.copy(alpha = 0.18f),
    onPrimaryContainer = Espresso,
    secondary = MochaMousse,
    onSecondary = OatCream,
    secondaryContainer = MochaMousse.copy(alpha = 0.20f),
    onSecondaryContainer = Espresso,
    tertiary = MochaMousse,
    background = OatCream,
    onBackground = Espresso,
    surface = OatCream,
    onSurface = Espresso,
    surfaceVariant = MochaMousse.copy(alpha = 0.16f),
    onSurfaceVariant = Espresso.copy(alpha = 0.72f),
    error = Terracotta,
    onError = OatCream,
    errorContainer = Terracotta.copy(alpha = 0.16f),
    onErrorContainer = Espresso

    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

@Composable
fun WakeMeUpTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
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