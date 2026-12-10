package com.zirakusa.qr.ui.theme

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color

/** Liquid glass morphism material styles for the QR app. */
enum class LiquidMaterial(
    val background: Color,
    val tint: Color? = null,
    val shadowOpacity: Float = 0.1f,
    val blurAmount: Float = 0f,
    val glassOpacity: Float = 0.8f
) {
    // Glass - transparent, crisp, minimal blur
    CLEAR(Color(0xFFFFFFFA), shadowOpacity = 0.05f, blurAmount = 2f, glassOpacity = 0.95f),

    // Glass - frosted, matte effect
    FROSTED(Color(0xFFFFFFFB), shadowOpacity = 0.08f, blurAmount = 8f, glassOpacity = 0.85f),

    // Glass + liquid - saturated, vibrant
    LIQUID(Color(0xFFFFFFFC), tint = Color(0xFFFF6B35), shadowOpacity = 0.12f, blurAmount = 12f, glassOpacity = 0.75f),

    // Glass + matte - satin finish
    SATIN(Color(0xFFFAF9F6), shadowOpacity = 0.07f, blurAmount = 6f, glassOpacity = 0.90f),

    // Dark glass - ahumado opaco
    SMOKED(Color(0xFF1A1A1D), shadowOpacity = 0.15f, blurAmount = 10f, glassOpacity = 0.80f),

    // Tinted glass - ámbar cálido
    AMBER(Color(0xFFFFE5B4), tint = Color(0xFFFF8C00), shadowOpacity = 0.10f, blurAmount = 8f, glassOpacity = 0.82f),

    // Soft glass - perla luminosa
    PEARL(Color(0xFFFFE9E5), tint = Color(0xFFFFB3BA), shadowOpacity = 0.09f, blurAmount = 10f, glassOpacity = 0.78f),

    // Dark glass - obsidiana profunda
    OBSIDIAN(Color(0xFF1A1A23), tint = Color(0xFF8B0000), shadowOpacity = 0.18f, blurAmount = 14f, glassOpacity = 0.75f),

    // Reflective glass - cromado brillante
    CHROME(Color(0xFFF0F0FF), tint = Color(0xFF87CEEB), shadowOpacity = 0.11f, blurAmount = 5f, glassOpacity = 0.88f),

    // Metal - aluminio cepillado
    ALUMINIUM(Color(0xFFFEFEFE), shadowOpacity = 0.06f, blurAmount = 3f, glassOpacity = 0.92f);

    /** Returns a color with liquid effect applied. */
    fun withGlass(): Color = background.copy(alpha = glassOpacity)
}

/** Global liquid theme state. */
object LiquidTheme {
    var currentMaterial by androidx.compose.runtime.mutableStateOf(LiquidMaterial.LIQUID)

    fun apply(material: LiquidMaterial) {
        currentMaterial = material
    }
}
