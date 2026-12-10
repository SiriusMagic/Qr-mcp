package com.zirakusa.qr.data

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint

/** Artistic barcode styles - applies liquid effects to 1D barcodes. */
enum class BarStyle {
    LIQUID,
    GRADIENT_UP,
    GRADIENT_DOWN,
    GLASS,
    SHADOW,
    NEON,
    METALLIC,
    CRYSTALLINE
}

/** Generator for artistic barcodes. */
object ArtisticBarcodes {

    /** Apply artistic style to a barcode bitmap. */
    fun applyStyle(
        barcodeBitmap: Bitmap,
        style: BarStyle,
        primaryColor: Int = 0xFF000000.toInt(),
        secondaryColor: Int = 0xFFFFFFFF.toInt()
    ): Bitmap {
        return when (style) {
            BarStyle.LIQUID -> applyLiquidBar(barcodeBitmap, primaryColor)
            BarStyle.GRADIENT_UP -> applyGradientUpBar(barcodeBitmap, primaryColor, secondaryColor)
            BarStyle.GRADIENT_DOWN -> applyGradientDownBar(barcodeBitmap, primaryColor, secondaryColor)
            BarStyle.GLASS -> applyGlassBar(barcodeBitmap)
            BarStyle.SHADOW -> applyShadowBar(barcodeBitmap, primaryColor)
            BarStyle.NEON -> applyNeonBar(barcodeBitmap, primaryColor)
            BarStyle.METALLIC -> applyMetallicBar(barcodeBitmap)
            BarStyle.CRYSTALLINE -> applyCrystallineBar(barcodeBitmap, primaryColor)
        }
    }

    private fun applyLiquidBar(bitmap: Bitmap, color: Int): Bitmap {
        val output = bitmap.copy(Bitmap.Config.ARGB_8888, true)
        val canvas = Canvas(output)
        val paint = Paint().apply {
            this.color = color
            alpha = 200
        }

        for (y in 0 until bitmap.height) {
            val curve = (Math.sin((y.toDouble() / bitmap.height) * Math.PI) * 20).toInt()
            paint.alpha = (200 - (y * 0.3f)).toInt()
            canvas.drawLine(0f, y.toFloat(), (bitmap.width + curve).toFloat(), y.toFloat(), paint)
        }
        return output
    }

    private fun applyGradientUpBar(bitmap: Bitmap, startColor: Int, endColor: Int): Bitmap {
        val output = bitmap.copy(Bitmap.Config.ARGB_8888, true)
        val canvas = Canvas(output)
        val paint = Paint()

        for (y in 0 until bitmap.height) {
            val ratio = y.toFloat() / bitmap.height
            paint.color = interpolateColor(startColor, endColor, ratio)
            canvas.drawLine(0f, y.toFloat(), bitmap.width.toFloat(), y.toFloat(), paint)
        }
        return output
    }

    private fun applyGradientDownBar(bitmap: Bitmap, startColor: Int, endColor: Int): Bitmap {
        val output = bitmap.copy(Bitmap.Config.ARGB_8888, true)
        val canvas = Canvas(output)
        val paint = Paint()

        for (y in 0 until bitmap.height) {
            val ratio = 1f - (y.toFloat() / bitmap.height)
            paint.color = interpolateColor(startColor, endColor, ratio)
            canvas.drawLine(0f, y.toFloat(), bitmap.width.toFloat(), y.toFloat(), paint)
        }
        return output
    }

    private fun applyGlassBar(bitmap: Bitmap): Bitmap {
        val output = bitmap.copy(Bitmap.Config.ARGB_8888, true)
        val canvas = Canvas(output)
        val paint = Paint().apply {
            color = 0xFFFFFFFF.toInt()
            alpha = 180
        }

        for (y in 0 until bitmap.height step 2) {
            if (y % 4 == 0) {
                canvas.drawLine(0f, y.toFloat(), bitmap.width.toFloat(), y.toFloat(), paint)
            }
        }
        return output
    }

    private fun applyShadowBar(bitmap: Bitmap, color: Int): Bitmap {
        val output = bitmap.copy(Bitmap.Config.ARGB_8888, true)
        val canvas = Canvas(output)

        val shadowPaint = Paint().apply {
            this.color = 0x44000000.toInt()
            setShadowLayer(8f, 2f, 2f, 0x44000000.toInt())
        }
        canvas.drawRect(0f, 0f, bitmap.width.toFloat(), bitmap.height.toFloat(), shadowPaint)

        val barPaint = Paint().apply { this.color = color }
        canvas.drawRect(0f, 0f, bitmap.width.toFloat(), (bitmap.height - 4).toFloat(), barPaint)

        return output
    }

    private fun applyNeonBar(bitmap: Bitmap, neonColor: Int): Bitmap {
        val output = bitmap.copy(Bitmap.Config.ARGB_8888, true)
        val canvas = Canvas(output)

        val paint = Paint().apply {
            color = neonColor
            setShadowLayer(12f, 0f, 0f, neonColor)
        }
        canvas.drawRect(0f, 0f, bitmap.width.toFloat(), bitmap.height.toFloat(), paint)
        return output
    }

    private fun applyMetallicBar(bitmap: Bitmap): Bitmap {
        val output = bitmap.copy(Bitmap.Config.ARGB_8888, true)
        val canvas = Canvas(output)
        val paint = Paint()

        val midpoint = bitmap.height / 2
        for (y in 0 until bitmap.height) {
            val brightness = if (y < midpoint) {
                (200 + (y * 0.3f)).toInt()
            } else {
                (200 - ((y - midpoint) * 0.3f)).toInt()
            }
            paint.color = android.graphics.Color.rgb(brightness, brightness, brightness)
            canvas.drawLine(0f, y.toFloat(), bitmap.width.toFloat(), y.toFloat(), paint)
        }
        return output
    }

    private fun applyCrystallineBar(bitmap: Bitmap, primaryColor: Int): Bitmap {
        val output = bitmap.copy(Bitmap.Config.ARGB_8888, true)
        val canvas = Canvas(output)
        val paint = Paint()

        val segmentWidth = bitmap.width / 8
        for (i in 0..8) {
            val x = i * segmentWidth
            val hue = ((i.toFloat() / 8) * 360)
            paint.color = android.graphics.Color.HSVToColor(floatArrayOf(hue, 0.6f, 0.95f))
            canvas.drawRect(x.toFloat(), 0f, (x + segmentWidth).toFloat(), bitmap.height.toFloat(), paint)
        }
        return output
    }

    private fun interpolateColor(color1: Int, color2: Int, factor: Float): Int {
        val r1 = android.graphics.Color.red(color1)
        val g1 = android.graphics.Color.green(color1)
        val b1 = android.graphics.Color.blue(color1)
        val a1 = android.graphics.Color.alpha(color1)

        val r2 = android.graphics.Color.red(color2)
        val g2 = android.graphics.Color.green(color2)
        val b2 = android.graphics.Color.blue(color2)
        val a2 = android.graphics.Color.alpha(color2)

        return android.graphics.Color.argb(
            (a1 + (a2 - a1) * factor).toInt(),
            (r1 + (r2 - r1) * factor).toInt(),
            (g1 + (g2 - g1) * factor).toInt(),
            (b1 + (b2 - b1) * factor).toInt()
        )
    }
}
