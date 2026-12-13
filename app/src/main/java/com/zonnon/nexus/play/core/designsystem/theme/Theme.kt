package com.zonnon.nexus.play.core.designsystem.theme

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.graphics.drawable.ColorDrawable
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import com.zonnon.nexus.play.R
import androidx.core.graphics.drawable.toDrawable
import com.zonnon.nexus.play.core.feature.settings.domain.model.AccentColor
import com.zonnon.nexus.play.core.feature.settings.domain.model.ThemeMode

/**
 * Vivid accent used for elements drawn on top of game artwork. In the light theme the
 * primary color is darkened for contrast on light surfaces, which would disappear over
 * dark cover images, so artwork overlays keep the saturated variant.
 */
val LocalArtworkAccent = staticCompositionLocalOf { NexusLime }

@Composable
@ReadOnlyComposable
fun artworkAccent(): Color = LocalArtworkAccent.current

object NexusSpacing {
    val xxs = 2.dp
    val xs = 4.dp
    val sm = 8.dp
    val md = 12.dp
    val lg = 16.dp
    val xl = 20.dp
    val xxl = 24.dp
    val xxxl = 32.dp
    val huge = 48.dp
}

object NexusRadius {
    val small = 12.dp
    val medium = 18.dp
    val large = 24.dp
    val xl = 28.dp
    val pill = 100.dp
}

val NexusShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp),
)

private fun darkScheme(accent: AccentColor): androidx.compose.material3.ColorScheme {
    val palette = accent.palette()
    return darkColorScheme(
        primary = palette.primary,
        onPrimary = palette.onPrimary,
        primaryContainer = palette.container,
        onPrimaryContainer = palette.onContainer,
        inversePrimary = palette.primary,
        secondary = NexusViolet,
        onSecondary = Color(0xFF160B33),
        secondaryContainer = Color(0xFF2A2145),
        onSecondaryContainer = Color(0xFFE6DEFF),
        tertiary = NexusCyan,
        onTertiary = Color(0xFF001418),
        tertiaryContainer = Color(0xFF0D3038),
        onTertiaryContainer = Color(0xFFBDF6FF),
        background = NexusInk,
        onBackground = NexusTextPrimary,
        surface = NexusInk,
        onSurface = NexusTextPrimary,
        surfaceVariant = NexusSurfaceElevated,
        onSurfaceVariant = NexusTextSecondary,
        surfaceTint = palette.primary,
        surfaceContainerLowest = NexusBlack,
        surfaceContainerLow = NexusSurface,
        surfaceContainer = Color(0xFF14171C),
        surfaceContainerHigh = NexusSurfaceElevated,
        surfaceContainerHighest = NexusSurfaceHigh,
        inverseSurface = NexusTextPrimary,
        inverseOnSurface = NexusInk,
        outline = NexusOutline,
        outlineVariant = Color(0xFF21252E),
        error = NexusRed,
        onError = Color(0xFF2A0505),
        errorContainer = Color(0xFF3B1010),
        onErrorContainer = Color(0xFFFFDAD6),
        scrim = Color(0xCC000000),
    )
}

private fun lightScheme(accent: AccentColor): androidx.compose.material3.ColorScheme {
    val palette = accent.lightPalette()
    return lightColorScheme(
        primary = palette.primary,
        onPrimary = palette.onPrimary,
        primaryContainer = palette.container,
        onPrimaryContainer = palette.onContainer,
        secondary = Color(0xFF6D4AE0),
        onSecondary = Color.White,
        secondaryContainer = Color(0xFFE7DEFF),
        onSecondaryContainer = Color(0xFF1D1040),
        tertiary = Color(0xFF007A8A),
        onTertiary = Color.White,
        background = NexusLightBackground,
        onBackground = NexusLightTextPrimary,
        surface = NexusLightBackground,
        onSurface = NexusLightTextPrimary,
        surfaceVariant = NexusLightSurfaceElevated,
        onSurfaceVariant = NexusLightTextSecondary,
        surfaceTint = palette.primary,
        surfaceContainerLowest = Color.White,
        surfaceContainerLow = NexusLightSurface,
        surfaceContainer = Color(0xFFF1F3F7),
        surfaceContainerHigh = NexusLightSurfaceElevated,
        surfaceContainerHighest = NexusLightSurfaceHigh,
        inverseSurface = NexusLightTextPrimary,
        inverseOnSurface = NexusLightBackground,
        outline = NexusLightOutline,
        outlineVariant = NexusLightOutlineVariant,
        error = Color(0xFFBA1A1A),
        onError = Color.White,
        scrim = Color(0x66000000),
    )
}

@Composable
fun NexusTheme(
    themeMode: ThemeMode = ThemeMode.DARK,
    accentColor: AccentColor = AccentColor.LIME,
    content: @Composable () -> Unit,
) {
    val darkTheme = when (themeMode) {
        ThemeMode.DARK -> true
        ThemeMode.LIGHT -> false
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }
    val colorScheme = if (darkTheme) darkScheme(accentColor) else lightScheme(accentColor)
    val view = LocalView.current
    if (!view.isInEditMode) {
        val activity = view.context.findActivity()
        LaunchedEffect(darkTheme) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                activity?.persistSplashTheme(darkTheme)
            }
        }
        SideEffect {
            val window = activity?.window ?: return@SideEffect
            window.setBackgroundDrawable(colorScheme.background.toArgb().toDrawable())
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }
    CompositionLocalProvider(LocalArtworkAccent provides accentColor.palette().primary) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = NexusTypography,
            shapes = NexusShapes,
            content = content,
        )
    }
}

@RequiresApi(Build.VERSION_CODES.S)
private fun Activity.persistSplashTheme(darkTheme: Boolean) {
    splashScreen.setSplashScreenTheme(
        if (darkTheme) R.style.Theme_NexusPlay_SplashDark
        else R.style.Theme_NexusPlay_SplashLight,
    )
}

private tailrec fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}
