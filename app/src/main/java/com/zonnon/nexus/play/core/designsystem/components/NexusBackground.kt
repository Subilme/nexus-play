package com.zonnon.nexus.play.core.designsystem.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance

@Composable
fun NexusBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val background = MaterialTheme.colorScheme.background
    val accent = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val isLight = background.luminance() > 0.5f
    val top = if (isLight) Color(0xFFFBFCFE) else Color(0xFF0C0E13)
    val bottom = if (isLight) Color(0xFFEDF0F5) else Color(0xFF07080A)
    val accentAlpha = if (isLight) 0.08f else 0.10f
    val secondaryAlpha = if (isLight) 0.05f else 0.07f

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(background)
    ) {
        Canvas(Modifier.fillMaxSize()) {
            drawRect(
                brush = Brush.verticalGradient(
                    colors = listOf(top, background, bottom),
                ),
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(accent.copy(alpha = accentAlpha), Color.Transparent),
                    center = Offset(size.width * 0.92f, size.height * 0.05f),
                    radius = size.width * 0.75f,
                ),
                radius = size.width * 0.75f,
                center = Offset(size.width * 0.92f, size.height * 0.05f),
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(secondary.copy(alpha = secondaryAlpha), Color.Transparent),
                    center = Offset(size.width * 0.02f, size.height * 0.5f),
                    radius = size.width * 0.7f,
                ),
                radius = size.width * 0.7f,
                center = Offset(size.width * 0.02f, size.height * 0.5f),
            )
        }
        content()
    }
}