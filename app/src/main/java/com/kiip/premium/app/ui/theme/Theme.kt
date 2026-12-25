package com.kiip.premium.app.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.core.view.WindowCompat

private val DeepBlue = Color(0xFF0A0E1A)
private val LightGray = Color(0xFFF5F5F5)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFFFC107), // PrimaryYellow
    secondary = Color(0xFF161B2E), // CardBlue
    background = DeepBlue,
    surface = DeepBlue,
    onBackground = Color.White,
    onSurface = Color.White,
    surfaceVariant = Color(0xFF1E293B),
    onSurfaceVariant = Color(0xFF94A3B8)
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF2563EB),
    secondary = Color(0xFFE0E0E0),
    background = LightGray,
    surface = Color.White,
    onBackground = Color.Black,
    onSurface = Color.Black,
    surfaceVariant = Color(0xFFF1F5F9),
    onSurfaceVariant = Color(0xFF64748B)
)

@Composable
fun MyApplicationQuiz2Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false, // Disable by default to favor custom colors
    primaryColor: Color? = null,
    secondaryColor: Color? = null,
    backgroundColor: Color? = null,
    surfaceColor: Color? = null,
    onSurfaceColor: Color? = null,
    onSurfaceVariantColor: Color? = null,
    content: @Composable () -> Unit
) {
    val baseColorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val colorScheme = baseColorScheme.copy(
        primary = primaryColor ?: baseColorScheme.primary,
        secondary = secondaryColor ?: baseColorScheme.secondary,
        background = backgroundColor ?: baseColorScheme.background,
        surface = surfaceColor ?: baseColorScheme.surface,
        onSurface = onSurfaceColor ?: baseColorScheme.onSurface,
        onSurfaceVariant = onSurfaceVariantColor ?: baseColorScheme.onSurfaceVariant
    )

    val view = LocalContext.current as? Activity
    SideEffect {
        view?.let { activity ->
            val window = activity.window
            window.statusBarColor = android.graphics.Color.TRANSPARENT
            WindowCompat.setDecorFitsSystemWindows(window, false)
            WindowCompat.getInsetsController(window, activity.findViewById(android.R.id.content)).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
