package com.example.wakemeup.ui.map.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

/** Plain pin with a hairline edge — same treatment as the map marker. */
@Composable
fun PinnedLocationIcon(
    active: Boolean = false,
    modifier: Modifier = Modifier
) {
    val primary = MaterialTheme.colorScheme.primary
    val edge = MaterialTheme.colorScheme.onSurface
    Canvas(modifier = modifier.size(34.dp)) {
        val w = size.width
        val h = size.height
        val c = w / 2f
        val head = Offset(c, h * 0.30f)
        val r = w * 0.22f
        val triangle = Path().apply {
            moveTo(c - r * 0.9f, h * 0.42f)
            lineTo(c + r * 0.9f, h * 0.42f)
            lineTo(c, h * 0.95f)
            close()
        }

        drawPath(triangle, edge, style = Stroke(width = 2f))
        drawCircle(color = edge, radius = r + 1f, center = head)
        drawCircle(color = primary, radius = r, center = head)
        drawPath(triangle, primary)
        drawCircle(color = edge, radius = w * 0.075f, center = head)

        if (active) {
            drawCircle(
                color = primary.copy(alpha = 0.5f),
                radius = w * 0.46f,
                center = Offset(c, h * 0.45f),
                style = Stroke(width = 1.5f)
            )
        }
    }
}
