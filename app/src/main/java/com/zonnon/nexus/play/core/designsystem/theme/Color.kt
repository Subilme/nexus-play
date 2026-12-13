package com.zonnon.nexus.play.core.designsystem.theme

import androidx.compose.ui.graphics.Color
import com.zonnon.nexus.play.core.feature.settings.domain.model.AccentColor

val NexusInk = Color(0xFF08090B)
val NexusBlack = Color(0xFF050608)
val NexusSurface = Color(0xFF111318)
val NexusSurfaceElevated = Color(0xFF181B22)
val NexusSurfaceHigh = Color(0xFF20242D)
val NexusOutline = Color(0xFF2C313C)
val NexusTextPrimary = Color(0xFFF4F6F8)
val NexusTextSecondary = Color(0xFF98A1B2)
val NexusTextTertiary = Color(0xFF6D7686)
val NexusLime = Color(0xFFD7FF3E)
val NexusMagenta = Color(0xFFFF4D9D)
val NexusCyan = Color(0xFF4DE8FF)
val NexusViolet = Color(0xFFA78BFA)
val NexusOrange = Color(0xFFFFB84D)
val NexusGreen = Color(0xFF67E8A5)
val NexusRed = Color(0xFFFF6B6B)
val NexusYellow = Color(0xFFFFD166)

// Light theme equivalents. Kept explicit so the dark theme stays exactly as designed.
val NexusLightBackground = Color(0xFFF7F8FA)
val NexusLightSurface = Color(0xFFFFFFFF)
val NexusLightSurfaceElevated = Color(0xFFEDEFF4)
val NexusLightSurfaceHigh = Color(0xFFE2E6EE)
val NexusLightOutline = Color(0xFFC2C7D2)
val NexusLightOutlineVariant = Color(0xFFDDE1E8)
val NexusLightTextPrimary = Color(0xFF121418)
val NexusLightTextSecondary = Color(0xFF555C6B)
val NexusLightTextTertiary = Color(0xFF7C8494)

data class AccentPalette(
    val primary: Color,
    val onPrimary: Color,
    val container: Color,
    val onContainer: Color,
)

fun AccentColor.palette(): AccentPalette = when (this) {
    AccentColor.LIME -> AccentPalette(
        primary = NexusLime,
        onPrimary = Color(0xFF101400),
        container = Color(0xFF2B3511),
        onContainer = Color(0xFFEAFFA3),
    )

    AccentColor.MAGENTA -> AccentPalette(
        primary = NexusMagenta,
        onPrimary = Color(0xFF1A020B),
        container = Color(0xFF3C1327),
        onContainer = Color(0xFFFFD0E3),
    )

    AccentColor.CYAN -> AccentPalette(
        primary = NexusCyan,
        onPrimary = Color(0xFF001418),
        container = Color(0xFF0D3038),
        onContainer = Color(0xFFBDF6FF),
    )

    AccentColor.VIOLET -> AccentPalette(
        primary = NexusViolet,
        onPrimary = Color(0xFF140A33),
        container = Color(0xFF291F4A),
        onContainer = Color(0xFFE2D9FF),
    )
}

fun AccentColor.lightPalette(): AccentPalette = when (this) {
    AccentColor.LIME -> AccentPalette(
        primary = Color(0xFF4F6B00),
        onPrimary = Color.White,
        container = Color(0xFFE6F5B8),
        onContainer = Color(0xFF1B2400),
    )

    AccentColor.MAGENTA -> AccentPalette(
        primary = Color(0xFFB00052),
        onPrimary = Color.White,
        container = Color(0xFFFFD9E6),
        onContainer = Color(0xFF3B0020),
    )

    AccentColor.CYAN -> AccentPalette(
        primary = Color(0xFF006470),
        onPrimary = Color.White,
        container = Color(0xFFB8EFFF),
        onContainer = Color(0xFF00202A),
    )

    AccentColor.VIOLET -> AccentPalette(
        primary = Color(0xFF5B3FC4),
        onPrimary = Color.White,
        container = Color(0xFFE8DEFF),
        onContainer = Color(0xFF1D1040),
    )
}

fun AccentColor.swatch(): Color = palette().primary
