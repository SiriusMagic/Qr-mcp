package com.zirakusa.qr.ui

import android.graphics.Bitmap
import com.zirakusa.qr.data.ArtisticCodes
import com.zirakusa.qr.data.ArtisticBarcodes
import com.zirakusa.qr.data.ArtisticStyle
import com.zirakusa.qr.data.BarStyle

/** Helper to apply artistic styles to generated codes. */
object ArtisticCodeHelper {

    /** Apply artistic QR style if selected, otherwise return original bitmap. */
    fun applyQrStyle(bitmap: Bitmap, style: ArtisticStyle?): Bitmap {
        return if (style != null) {
            ArtisticCodes.applyStyle(bitmap, style)
        } else {
            bitmap
        }
    }

    /** Apply artistic barcode style if selected, otherwise return original bitmap. */
    fun applyBarcodeStyle(bitmap: Bitmap, style: BarStyle?): Bitmap {
        return if (style != null) {
            ArtisticBarcodes.applyStyle(bitmap, style)
        } else {
            bitmap
        }
    }
}
