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

private val QuickResolveLightColorScheme = lightColorScheme(
    primary = OceanBluePrimary,
    onPrimary = Color.White,
    primaryContainer = SkyFixedContainer,
    onPrimaryContainer = OceanBlueDark,
    secondary = OceanBlueDark,
    onSecondary = Color.White,
    secondaryContainer = SkyFixedContainer,
    onSecondaryContainer = OceanBlueDeep,
    tertiary = EmeraldPrimary,
    onTertiary = Color.White,
    tertiaryContainer = EmeraldSoftBg,
    onTertiaryContainer = EmeraldDark,
    background = SlateBackground,
    onBackground = SlateOnSurface,
    surface = SlateBackground,
    onSurface = SlateOnSurface,
    surfaceVariant = SlateSurfaceLow,
    onSurfaceVariant = SlateOnSurfaceVariant,
    surfaceContainerLowest = SurfaceWhite,
    surfaceContainerLow = SlateSurfaceLow,
    surfaceContainer = SlateSurfaceHigh,
    surfaceContainerHigh = SlateSurfaceHigh,
    surfaceContainerHighest = SkyFixedContainer,
    outline = SlateOutline,
    outlineVariant = SlateBorder,
    error = ErrorRed,
    onError = Color.White,
    errorContainer = ErrorContainerLight,
    onErrorContainer = Color(0xFF93000A),
)

private val QuickResolveDarkColorScheme = darkColorScheme(
    primary = Color(0xFF38BDF8),
    onPrimary = OceanBlueDeep,
    primaryContainer = OceanBlueDark,
    onPrimaryContainer = SkyFixedContainer,
    secondary = Color(0xFF7DD3FC),
    onSecondary = OceanBlueDeep,
    secondaryContainer = Color(0xFF0C4A6E),
    onSecondaryContainer = SkyFixedContainer,
    tertiary = Color(0xFF34D399),
    onTertiary = Color(0xFF002113),
    tertiaryContainer = Color(0xFF065F46),
    onTertiaryContainer = Color(0xFFD1FAE5),
    background = Color(0xFF0F172A),
    onBackground = Color(0xFFF8FAFC),
    surface = Color(0xFF0F172A),
    onSurface = Color(0xFFF8FAFC),
    surfaceVariant = Color(0xFF1E293B),
    onSurfaceVariant = Color(0xFFCBD5E1),
    surfaceContainerLowest = Color(0xFF1E293B),
    surfaceContainerLow = Color(0xFF1E293B),
    surfaceContainer = Color(0xFF334155),
    surfaceContainerHigh = Color(0xFF334155),
    outline = Color(0xFF64748B),
    outlineVariant = Color(0xFF475569),
)

@Composable
fun QuickResolveTheme(
    darkTheme: Boolean = false,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> QuickResolveDarkColorScheme
        else -> QuickResolveLightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        content = content,
    )
}

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    QuickResolveTheme(darkTheme = darkTheme, dynamicColor = dynamicColor, content = content)
}
