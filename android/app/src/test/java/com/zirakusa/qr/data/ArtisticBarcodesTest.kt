package com.zirakusa.qr.data

import android.graphics.Bitmap
import org.junit.Assert.assertNotNull
import org.junit.Test

class ArtisticBarcodesTest {

    @Test
    fun testLiquidBarStyle() {
        val testBitmap = createTestBarcode(300, 100)
        val result = ArtisticBarcodes.applyStyle(testBitmap, BarStyle.LIQUID)
        assertNotNull(result)
        assert(result.width == 300 && result.height == 100)
    }

    @Test
    fun testGradientUpBarStyle() {
        val testBitmap = createTestBarcode(300, 100)
        val result = ArtisticBarcodes.applyStyle(testBitmap, BarStyle.GRADIENT_UP)
        assertNotNull(result)
    }

    @Test
    fun testGradientDownBarStyle() {
        val testBitmap = createTestBarcode(300, 100)
        val result = ArtisticBarcodes.applyStyle(testBitmap, BarStyle.GRADIENT_DOWN)
        assertNotNull(result)
    }

    @Test
    fun testGlassBarStyle() {
        val testBitmap = createTestBarcode(300, 100)
        val result = ArtisticBarcodes.applyStyle(testBitmap, BarStyle.GLASS)
        assertNotNull(result)
    }

    @Test
    fun testNeonBarStyle() {
        val testBitmap = createTestBarcode(300, 100)
        val result = ArtisticBarcodes.applyStyle(testBitmap, BarStyle.NEON)
        assertNotNull(result)
    }

    @Test
    fun testMetallicBarStyle() {
        val testBitmap = createTestBarcode(300, 100)
        val result = ArtisticBarcodes.applyStyle(testBitmap, BarStyle.METALLIC)
        assertNotNull(result)
    }

    @Test
    fun testCrystallineBarStyle() {
        val testBitmap = createTestBarcode(300, 100)
        val result = ArtisticBarcodes.applyStyle(testBitmap, BarStyle.CRYSTALLINE)
        assertNotNull(result)
    }

    private fun createTestBarcode(width: Int, height: Int): Bitmap {
        return Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
    }
}
