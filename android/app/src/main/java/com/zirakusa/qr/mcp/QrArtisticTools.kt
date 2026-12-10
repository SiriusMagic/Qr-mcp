package com.zirakusa.qr.mcp

import android.graphics.Bitmap
import com.zirakusa.qr.data.ArtisticCodes
import com.zirakusa.qr.data.ArtisticStyle
import com.zirakusa.qr.data.ArtisticBarcodes
import com.zirakusa.qr.data.BarStyle
import com.zirakusa.qr.data.BarFormat
import com.zirakusa.qr.data.Codes

/** MCP tools for creating artistic QR codes and barcodes with Arka. */
object QrArtisticTools {

    /** Create an artistic QR code and return as PNG bytes. */
    fun makeArtisticQr(
        text: String,
        style: String = "liquid"
    ): ByteArray? {
        if (text.isBlank()) return null

        val artisticStyle = try {
            ArtisticStyle.valueOf(style.uppercase())
        } catch (e: IllegalArgumentException) {
            ArtisticStyle.LIQUID
        }

        val grid = runCatching { Codes.encode(text) }.getOrNull() ?: return null
        val qrBitmap = Bitmap.createBitmap(500, 500, Bitmap.Config.ARGB_8888)
        val canvas = android.graphics.Canvas(qrBitmap)

        // Draw white background
        canvas.drawColor(android.graphics.Color.WHITE)

        // Draw QR code
        val cell = 500f / grid.size
        val paint = android.graphics.Paint().apply { color = android.graphics.Color.BLACK }

        for (y in 0 until grid.size) {
            for (x in 0 until grid.size) {
                if (grid[x, y]) {
                    canvas.drawRect(x * cell, y * cell, (x + 1) * cell, (y + 1) * cell, paint)
                }
            }
        }

        // Apply artistic style
        val styledBitmap = ArtisticCodes.applyStyle(qrBitmap, artisticStyle)

        // Convert to PNG
        return bitmapToPng(styledBitmap)
    }

    /** Create an artistic barcode and return as PNG bytes. */
    fun makeArtisticBarcode(
        text: String,
        format: String = "code_128",
        style: String = "liquid"
    ): ByteArray? {
        if (text.isBlank()) return null

        val barFormat = try {
            BarFormat.valueOf(format.uppercase().replace("-", "_"))
        } catch (e: IllegalArgumentException) {
            BarFormat.CODE_128
        }

        val barStyle = try {
            BarStyle.valueOf(style.uppercase().replace("-", "_"))
        } catch (e: IllegalArgumentException) {
            BarStyle.LIQUID
        }

        val bars = Codes.bars(text, barFormat) ?: return null
        val barcodeBitmap = Bitmap.createBitmap(400, 150, Bitmap.Config.ARGB_8888)
        val canvas = android.graphics.Canvas(barcodeBitmap)

        // Draw white background
        canvas.drawColor(android.graphics.Color.WHITE)

        // Draw barcode
        val cell = 400f / bars.size
        val paint = android.graphics.Paint().apply { color = android.graphics.Color.BLACK }

        for (x in 0 until bars.size) {
            if (bars[x]) {
                canvas.drawRect(x * cell, 0f, (x + 1) * cell, 120f, paint)
            }
        }

        // Apply artistic style
        val styledBitmap = ArtisticBarcodes.applyStyle(barcodeBitmap, barStyle)

        // Convert to PNG
        return bitmapToPng(styledBitmap)
    }

    /** Convert bitmap to PNG byte array. */
    private fun bitmapToPng(bitmap: Bitmap): ByteArray {
        val stream = java.io.ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream)
        return stream.toByteArray()
    }
}

/** Available artistic QR styles for Arka. */
val ARTISTIC_QR_STYLES = listOf(
    "liquid", "frosted", "chrome", "obsidian", "amber",
    "pearl", "pixelated", "gradient", "neon", "holographic"
)

/** Available artistic barcode styles for Arka. */
val ARTISTIC_BAR_STYLES = listOf(
    "liquid", "gradient_up", "gradient_down", "glass", "shadow",
    "neon", "metallic", "crystalline"
)

/** Available barcode formats for Arka. */
val BARCODE_FORMATS = listOf(
    "ean_13", "ean_8", "upc_a", "code_128", "code_39"
)
