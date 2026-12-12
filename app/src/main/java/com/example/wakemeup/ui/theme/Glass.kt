package com.example.wakemeup.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import dev.chrisbanes.haze.HazeStyle
import dev.chrisbanes.haze.HazeTint

/** Light, lens-like frosted style in the spirit of Apple's Liquid Glass. */
@Composable
fun liquidGlassStyle(): HazeStyle = HazeStyle(
    backgroundColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.55f),
    tints = listOf(HazeTint(MaterialTheme.colorScheme.surface.copy(alpha = 0.35f))),
    blurRadius = 26.dp,
    noiseFactor = 0.08f
)

/** Hairline highlight that runs across the top edge of glass surfaces. */
val GlassEdge: Brush = Brush.linearGradient(
    colors = listOf(
        Color.White.copy(alpha = 0.85f),
        Terracotta.copy(alpha = 0.35f),
        Color.White.copy(alpha = 0.50f)
    )
)

@Composable
fun glassText(): Color = MaterialTheme.colorScheme.onSurface

@Composable
fun glassTextMuted(): Color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.68f)

@Composable
fun glassSurface(): Color = MaterialTheme.colorScheme.surface
