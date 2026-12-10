package com.zirakusa.qr.data

import android.graphics.Bitmap
import org.junit.Assert.assertNotNull
import org.junit.Test

class ArtisticCodesTest {

    @Test
    fun testLiquidStyleApplication() {
        val testBitmap = createTestBitmap(100, 100)
        val result = ArtisticCodes.applyStyle(testBitmap, ArtisticStyle.LIQUID)
        assertNotNull(result)
        assert(result.width == 100 && result.height == 100)
    }

    @Test
    fun testFrostedStyleApplication() {
        val testBitmap = createTestBitmap(100, 100)
        val result = ArtisticCodes.applyStyle(testBitmap, ArtisticStyle.FROSTED)
        assertNotNull(result)
    }

    @Test
    fun testPixelatedStyleApplication() {
        val testBitmap = createTestBitmap(100, 100)
        val result = ArtisticCodes.applyStyle(testBitmap, ArtisticStyle.PIXELATED)
        assertNotNull(result)
    }

    @Test
    fun testGradientStyleApplication() {
        val testBitmap = createTestBitmap(100, 100)
        val result = ArtisticCodes.applyStyle(testBitmap, ArtisticStyle.GRADIENT)
        assertNotNull(result)
    }

    @Test
    fun testNeonStyleApplication() {
        val testBitmap = createTestBitmap(100, 100)
        val result = ArtisticCodes.applyStyle(testBitmap, ArtisticStyle.NEON)
        assertNotNull(result)
    }

    @Test
    fun testHolographicStyleApplication() {
        val testBitmap = createTestBitmap(100, 100)
        val result = ArtisticCodes.applyStyle(testBitmap, ArtisticStyle.HOLOGRAPHIC)
        assertNotNull(result)
    }

    private fun createTestBitmap(width: Int, height: Int): Bitmap {
        return Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
    }
}
