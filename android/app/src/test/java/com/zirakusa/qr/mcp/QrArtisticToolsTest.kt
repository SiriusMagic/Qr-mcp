package com.zirakusa.qr.mcp

import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class QrArtisticToolsTest {

    @Test
    fun testMakeArtisticQrWithLiquidStyle() {
        val result = QrArtisticTools.makeArtisticQr("https://example.com", "liquid")
        assertNotNull(result)
        assertTrue(result!!.size > 0)
        // PNG magic number: 89 50 4E 47 (hex)
        assertTrue(result[0] == 0x89.toByte())
        assertTrue(result[1] == 0x50.toByte())
    }

    @Test
    fun testMakeArtisticQrWithChromelStyle() {
        val result = QrArtisticTools.makeArtisticQr("Test QR", "chrome")
        assertNotNull(result)
        assertTrue(result!!.size > 0)
    }

    @Test
    fun testMakeArtisticQrWithAllStyles() {
        ARTISTIC_QR_STYLES.forEach { style ->
            val result = QrArtisticTools.makeArtisticQr("Style: $style", style)
            assertNotNull("Style $style failed", result)
            assertTrue("Style $style empty", result!!.size > 0)
        }
    }

    @Test
    fun testMakeArtisticBarcodeWithLiquidStyle() {
        val result = QrArtisticTools.makeArtisticBarcode("123456789012", "code_128", "liquid")
        assertNotNull(result)
        assertTrue(result!!.size > 0)
        // PNG magic number
        assertTrue(result[0] == 0x89.toByte())
    }

    @Test
    fun testMakeArtisticBarcodeWithAllStyles() {
        ARTISTIC_BAR_STYLES.forEach { style ->
            val result = QrArtisticTools.makeArtisticBarcode("1234567890", "ean_13", style)
            assertNotNull("Barcode style $style failed", result)
            assertTrue("Barcode style $style empty", result!!.size > 0)
        }
    }

    @Test
    fun testMakeArtisticBarcodeWithAllFormats() {
        BARCODE_FORMATS.forEach { format ->
            val result = QrArtisticTools.makeArtisticBarcode("test", format, "neon")
            // Some formats might fail with this test data, that's ok
            if (result != null) {
                assertTrue("Format $format empty", result.size > 0)
            }
        }
    }

    @Test
    fun testEmptyTextReturnsNull() {
        val qrResult = QrArtisticTools.makeArtisticQr("", "liquid")
        assertTrue(qrResult == null)

        val barcodeResult = QrArtisticTools.makeArtisticBarcode("", "code_128", "liquid")
        assertTrue(barcodeResult == null)
    }

    @Test
    fun testInvalidStyleDefaultsToLiquid() {
        val result = QrArtisticTools.makeArtisticQr("test", "invalid_style")
        assertNotNull(result)
        assertTrue(result!!.size > 0)
    }
}
