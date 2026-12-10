package com.zirakusa.qr.data

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import androidx.core.graphics.alpha
import androidx.core.graphics.blue
import androidx.core.graphics.green
import androidx.core.graphics.red

/** Artistic QR code styles. */
enum class ArtisticStyle {
    LIQUID,      // Liquid glass effect
    FROSTED,     // Frosted glass
    CHROME,      // Reflective chrome
    OBSIDIAN,    // Dark obsidian
    AMBER,       // Warm amber tint
    PEARL,       // Soft pearlescent
    PIXELATED,   // Bold pixel effect
    GRADIENT,    // Color gradient
    NEON,        // Neon glow
    HOLOGRAPHIC  // Holographic shimmer
}

/** Generator for artistic QR codes and barcodes. */
object ArtisticCodes {

    /** Apply artistic style to a QR code bitmap. */
    fun applyStyle(
        qrBitmap: Bitmap,
        style: ArtisticStyle,
        tintColor: Int = 0xFF000000.toInt()
    ): Bitmap {
        val output = qrBitmap.copy(Bitmap.Config.ARGB_8888, true)

        return when (style) {
            ArtisticStyle.LIQUID -> applyLiquidEffect(output, tintColor)
            ArtisticStyle.FROSTED -> applyFrostedEffect(output)
            ArtisticStyle.CHROME -> applyChromeEffect(output)
            ArtisticStyle.OBSIDIAN -> applyObsidianEffect(output, tintColor)
            ArtisticStyle.AMBER -> applyAmberEffect(output)
            ArtisticStyle.PEARL -> applyPearlEffect(output)
            ArtisticStyle.PIXELATED -> applyPixelatedEffect(output)
            ArtisticStyle.GRADIENT -> applyGradientEffect(output, tintColor)
            ArtisticStyle.NEON -> applyNeonEffect(output, tintColor)
            ArtisticStyle.HOLOGRAPHIC -> applyHolographicEffect(output)
        }
    }

    private fun applyLiquidEffect(bitmap: Bitmap, tintColor: Int): Bitmap {
        val output = bitmap.copy(Bitmap.Config.ARGB_8888, true)
        val canvas = Canvas(output)
        val paint = Paint().apply {
            alpha = 220
            color = tintColor
        }
        canvas.drawRect(0f, 0f, output.width.toFloat(), output.height.toFloat(), paint)
        return output
    }

    private fun applyFrostedEffect(bitmap: Bitmap): Bitmap {
        val canvas = Canvas(bitmap)
        val paint = Paint().apply {
            alpha = 180
            color = 0xFFFFFFFF.toInt()
        }
        for (x in 0 until bitmap.width step 2) {
            for (y in 0 until bitmap.height step 2) {
                if ((x + y) % 4 == 0) canvas.drawPoint(x.toFloat(), y.toFloat(), paint)
            }
        }
        return bitmap
    }

    private fun applyChromeEffect(bitmap: Bitmap): Bitmap {
        val output = bitmap.copy(Bitmap.Config.ARGB_8888, true)
        val pixels = IntArray(bitmap.width * bitmap.height)
        output.getPixels(pixels, 0, bitmap.width, 0, 0, bitmap.width, bitmap.height)

        for (i in pixels.indices) {
            val pixel = pixels[i]
            val brightness = (pixel.red + pixel.green + pixel.blue) / 3
            pixels[i] = android.graphics.Color.rgb(brightness, brightness, brightness + 30)
        }
        output.setPixels(pixels, 0, bitmap.width, 0, 0, bitmap.width, bitmap.height)
        return output
    }

    private fun applyObsidianEffect(bitmap: Bitmap, tintColor: Int): Bitmap {
        val canvas = Canvas(bitmap)
        val paint = Paint().apply {
            alpha = 200
            color = tintColor
        }
        canvas.drawRect(0f, 0f, bitmap.width.toFloat(), bitmap.height.toFloat(), paint)
        return bitmap
    }

    private fun applyAmberEffect(bitmap: Bitmap): Bitmap {
        val output = bitmap.copy(Bitmap.Config.ARGB_8888, true)
        val pixels = IntArray(bitmap.width * bitmap.height)
        output.getPixels(pixels, 0, bitmap.width, 0, 0, bitmap.width, bitmap.height)

        for (i in pixels.indices) {
            val pixel = pixels[i]
            val newColor = android.graphics.Color.rgb(
                (pixel.red * 1.1).toInt().coerceAtMost(255),
                (pixel.green * 0.9).toInt(),
                (pixel.blue * 0.7).toInt()
            )
            pixels[i] = newColor
        }
        output.setPixels(pixels, 0, bitmap.width, 0, 0, bitmap.width, bitmap.height)
        return output
    }

    private fun applyPearlEffect(bitmap: Bitmap): Bitmap {
        val canvas = Canvas(bitmap)
        val paint = Paint().apply {
            alpha = 100
            color = 0xFFFFB3BA.toInt()
        }
        canvas.drawRect(0f, 0f, bitmap.width.toFloat(), bitmap.height.toFloat(), paint)
        return bitmap
    }

    private fun applyPixelatedEffect(bitmap: Bitmap): Bitmap {
        val pixelSize = 4
        val output = Bitmap.createBitmap(bitmap.width, bitmap.height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(output)

        for (x in 0 until bitmap.width step pixelSize) {
            for (y in 0 until bitmap.height step pixelSize) {
                val pixel = bitmap.getPixel(x, y)
                val paint = Paint().apply { color = pixel }
                canvas.drawRect(x.toFloat(), y.toFloat(), (x + pixelSize).toFloat(), (y + pixelSize).toFloat(), paint)
            }
        }
        return output
    }

    private fun applyGradientEffect(bitmap: Bitmap, startColor: Int): Bitmap {
        val output = bitmap.copy(Bitmap.Config.ARGB_8888, true)
        val canvas = Canvas(output)
        val paint = Paint().apply { alpha = 150 }

        for (y in 0 until bitmap.height) {
            val ratio = y.toFloat() / bitmap.height
            paint.color = interpolateColor(startColor, 0xFFFFFFFF.toInt(), ratio)
            canvas.drawLine(0f, y.toFloat(), bitmap.width.toFloat(), y.toFloat(), paint)
        }
        return output
    }

    private fun applyNeonEffect(bitmap: Bitmap, neonColor: Int): Bitmap {
        val canvas = Canvas(bitmap)
        val paint = Paint().apply {
            alpha = 230
            color = neonColor
            setShadowLayer(8f, 0f, 0f, neonColor)
        }
        canvas.drawRect(0f, 0f, bitmap.width.toFloat(), bitmap.height.toFloat(), paint)
        return bitmap
    }

    private fun applyHolographicEffect(bitmap: Bitmap): Bitmap {
        val output = bitmap.copy(Bitmap.Config.ARGB_8888, true)
        val canvas = Canvas(output)
        val paint = Paint()

        for (x in 0 until bitmap.width step 3) {
            val hue = ((x.toFloat() / bitmap.width) * 360)
            paint.color = android.graphics.Color.HSVToColor(floatArrayOf(hue, 0.8f, 0.9f))
            paint.alpha = 100
            canvas.drawLine(x.toFloat(), 0f, x.toFloat(), bitmap.height.toFloat(), paint)
        }
        return output
    }

    private fun interpolateColor(color1: Int, color2: Int, factor: Float): Int {
        val r1 = color1.red
        val g1 = color1.green
        val b1 = color1.blue
        val a1 = color1.alpha

        val r2 = color2.red
        val g2 = color2.green
        val b2 = color2.blue
        val a2 = color2.alpha

        return android.graphics.Color.argb(
            (a1 + (a2 - a1) * factor).toInt(),
            (r1 + (r2 - r1) * factor).toInt(),
            (g1 + (g2 - g1) * factor).toInt(),
            (b1 + (b2 - b1) * factor).toInt()
        )
    }
}
