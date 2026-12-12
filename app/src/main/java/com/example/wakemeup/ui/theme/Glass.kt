package com.example.wakemeup.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import dev.chrisbanes.haze.HazeStyle

/** Dark frosted-glass style used throughout the map UI. */
@Composable
fun glassStyle(): HazeStyle = HazeStyle(
    backgroundColor = Color(0xE60B1020),
    tints = emptyList(),
    blurRadius = 22.dp
)

/** Light border used on frosted surfaces. */
val GlassBorder = Color(0x33FFFFFF)
val GlassText = Color.White
val GlassTextMuted = Color(0xB3FFFFFF)
