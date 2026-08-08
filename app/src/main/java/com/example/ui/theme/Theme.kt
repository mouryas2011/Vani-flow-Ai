package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = VaaniPurplePrimary,
    onPrimary = Color.White,
    primaryContainer = VaaniPurpleDark,
    onPrimaryContainer = Color.White,
    secondary = VaaniEmeraldSecondary,
    onSecondary = Color.White,
    background = VaaniDarkSurface,
    onBackground = Color.White,
    surface = VaaniDarkCard,
    onSurface = Color.White,
    surfaceVariant = VaaniDarkBorder,
    onSurfaceVariant = Color(0xFFCBD5E1)
)

private val LightColorScheme = lightColorScheme(
    primary = VaaniPurplePrimary,
    onPrimary = Color.White,
    primaryContainer = VaaniPurpleBg,
    onPrimaryContainer = VaaniPurplePrimary,
    secondary = VaaniEmeraldSecondary,
    onSecondary = Color.White,
    background = VaaniLightBg,
    onBackground = VaaniTextPrimary,
    surface = VaaniLightCard,
    onSurface = VaaniTextPrimary,
    surfaceVariant = Color(0xFFF1F5F9),
    onSurfaceVariant = VaaniTextSecondary
)

@Composable
fun VaaniFlowTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Use our crisp custom SaaS brand colors by default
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
