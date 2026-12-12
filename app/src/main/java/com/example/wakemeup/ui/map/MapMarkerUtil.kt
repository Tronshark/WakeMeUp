package com.example.wakemeup.ui.map

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.drawable.BitmapDrawable
import android.graphics.drawable.Drawable

/**
 * Solid pin marker for the destination on the map (no surrounding circle).
 * In dark mode the whole map view is colour-inverted, so the source colour is
 * pre-inverted here to end up terracotta on screen.
 */
fun createPinMarkerIcon(context: Context, inverted: Boolean = false): Drawable {
    val size = 96
    val bitmap = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(bitmap)
    val c = size / 2f
    val accent = if (inverted) Color.parseColor("#3FAFD5") else Color.parseColor("#C0502A")
    val outline = if (inverted) Color.parseColor("#000000") else Color.parseColor("#FFFFFF")

    val pin = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = accent
        style = Paint.Style.FILL
    }
    // white/black hairline makes the pin readable on any tile
    val edge = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = outline
        style = Paint.Style.STROKE
        strokeWidth = 4f
    }

    val body = Path().apply {
        moveTo(c, c + 34f)
        cubicTo(c - 6f, c + 26f, c - 20f, c + 12f, c - 20f, c - 2f)
        addCircle(c, c - 4f, 20f, Path.Direction.CW)
        cubicTo(c + 20f, c + 12f, c + 6f, c + 26f, c, c + 34f)
        close()
    }
    canvas.drawPath(body, edge)
    canvas.drawPath(body, pin)
    canvas.drawCircle(c, c - 4f, 7f, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = outline })

    return BitmapDrawable(context.resources, bitmap)
}
