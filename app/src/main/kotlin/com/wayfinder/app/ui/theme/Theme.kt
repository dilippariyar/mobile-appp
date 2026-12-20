package com.wayfinder.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val WayfinderLightColors = lightColorScheme(
    primary = Color(0xFF145A45),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFCCEADF),
    onPrimaryContainer = Color(0xFF072B20),
    secondary = Color(0xFF8C5319),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFFFE1C2),
    onSecondaryContainer = Color(0xFF311900),
    tertiary = Color(0xFF28597C),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFCDE5F8),
    onTertiaryContainer = Color(0xFF00243C),
    background = Color(0xFFF6F7F4),
    onBackground = Color(0xFF161C19),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF161C19),
    surfaceVariant = Color(0xFFE1E8E4),
    onSurfaceVariant = Color(0xFF3D4A44),
    outline = Color(0xFF5D6B64),
    outlineVariant = Color(0xFFC2CDC7),
    error = Color(0xFFB3261E),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFF9DEDC),
    onErrorContainer = Color(0xFF410E0B)
)

private val WayfinderDarkColors = darkColorScheme(
    primary = Color(0xFF7CDAB8),
    onPrimary = Color(0xFF003828),
    primaryContainer = Color(0xFF0F4C39),
    onPrimaryContainer = Color(0xFFD0F5E7),
    secondary = Color(0xFFF7BC7E),
    onSecondary = Color(0xFF4C2700),
    secondaryContainer = Color(0xFF6B3A08),
    onSecondaryContainer = Color(0xFFFFE4C7),
    tertiary = Color(0xFF9ACCF2),
    onTertiary = Color(0xFF003351),
    tertiaryContainer = Color(0xFF154969),
    onTertiaryContainer = Color(0xFFD3E9FB),
    background = Color(0xFF0F1512),
    onBackground = Color(0xFFE6ECE8),
    surface = Color(0xFF161E1A),
    onSurface = Color(0xFFE6ECE8),
    surfaceVariant = Color(0xFF28332E),
    onSurfaceVariant = Color(0xFFC4D1CA),
    outline = Color(0xFF8C9B93),
    outlineVariant = Color(0xFF3E4B44),
    error = Color(0xFFF2B8B5),
    onError = Color(0xFF601410),
    errorContainer = Color(0xFF8C1D18),
    onErrorContainer = Color(0xFFF9DEDC)
)

private val WayfinderHighContrastLight = lightColorScheme(
    primary = Color(0xFF003D2B),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFB8E2D2),
    onPrimaryContainer = Color(0xFF001C13),
    secondary = Color(0xFF633300),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFFFD8A8),
    onSecondaryContainer = Color(0xFF241100),
    tertiary = Color(0xFF00375A),
    onTertiary = Color(0xFFFFFFFF),
    background = Color(0xFFFFFFFF),
    onBackground = Color(0xFF000000),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF000000),
    surfaceVariant = Color(0xFFE2E5E3),
    onSurfaceVariant = Color(0xFF1A221E),
    outline = Color(0xFF26302B),
    outlineVariant = Color(0xFF54615A),
    error = Color(0xFF8C0000),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF330000)
)

private val WayfinderHighContrastDark = darkColorScheme(
    primary = Color(0xFF9DF0CF),
    onPrimary = Color(0xFF001F15),
    primaryContainer = Color(0xFF00513A),
    onPrimaryContainer = Color(0xFFFFFFFF),
    secondary = Color(0xFFFFCF86),
    onSecondary = Color(0xFF2B1500),
    secondaryContainer = Color(0xFF6A3D00),
    onSecondaryContainer = Color(0xFFFFFFFF),
    tertiary = Color(0xFFB8E0FF),
    onTertiary = Color(0xFF001D30),
    background = Color(0xFF000000),
    onBackground = Color(0xFFFFFFFF),
    surface = Color(0xFF0B0E0C),
    onSurface = Color(0xFFFFFFFF),
    surfaceVariant = Color(0xFF1F2723),
    onSurfaceVariant = Color(0xFFF0F5F2),
    outline = Color(0xFFC9D4CE),
    outlineVariant = Color(0xFF8E9C94),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF3B0000),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFFFFF)
)

private val WayfinderTypography = Typography(
    headlineLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp,
        lineHeight = 34.sp
    ),
    headlineMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp,
        lineHeight = 28.sp
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 19.sp,
        lineHeight = 25.sp
    ),
    titleMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 22.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 21.sp
    ),
    labelLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    labelMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp
    )
)

@Composable
fun WayfinderTheme(
    darkTheme: Boolean,
    highContrast: Boolean,
    content: @Composable () -> Unit
) {
    val colors = when {
        darkTheme && highContrast -> WayfinderHighContrastDark
        darkTheme -> WayfinderDarkColors
        highContrast -> WayfinderHighContrastLight
        else -> WayfinderLightColors
    }

    MaterialTheme(
        colorScheme = colors,
        typography = WayfinderTypography,
        content = content
    )
}
