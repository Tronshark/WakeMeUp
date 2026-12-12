package com.example.wakemeup.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import dev.chrisbanes.haze.HazeStyle
import dev.chrisbanes.haze.HazeTint

/** Light, lens-like frosted style in the spirit of Apple's Liquid Glass. */
@Composable
fun liquidGlassStyle(): HazeStyle = HazeStyle(
    backgroundColor = Color.White.copy(alpha = 0.32f),
    tints = listOf(HazeTint(Color.White.copy(alpha = 0.28f))),
    blurRadius = 26.dp,
    noiseFactor = 0.08f
)

/** Hairline highlight that runs across the top edge of glass surfaces. */
val GlassEdge: Brush = Brush.linearGradient(
    colors = listOf(
        Color.White.copy(alpha = 0.90f),
        Color.White.copy(alpha = 0.08f),
        Color.White.copy(alpha = 0.55f)
    )
)

val GlassText = Color(0xFF111318)
val GlassTextMuted = Color(0x99111318)
