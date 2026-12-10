package com.zirakusa.qr.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import com.zirakusa.qr.ui.theme.LiquidMaterial
import com.zirakusa.qr.ui.theme.LiquidTheme
import com.zirakusa.qr.ui.theme.QrColors

/** Liquid glass button with blur and shadow effects. */
@Composable
fun LiquidButton(
    text: String,
    onClick: () -> Unit,
    material: LiquidMaterial = LiquidMaterial.LIQUID,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    val backgroundColor = material.withGlass()
    val textColor = if (material in listOf(LiquidMaterial.SMOKED, LiquidMaterial.OBSIDIAN))
        Color.White else QrColors.Text

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(backgroundColor)
            .blur(material.blurAmount.dp)
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(12.dp),
                ambientColor = Color.Black.copy(alpha = material.shadowOpacity)
            )
            .clickable(enabled = enabled) { onClick() }
            .padding(horizontal = 24.dp, vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = textColor,
            fontSize = 14.sp,
            modifier = Modifier.padding(4.dp)
        )
    }
}

/** Liquid glass card with frosted glass effect. */
@Composable
fun LiquidCard(
    modifier: Modifier = Modifier,
    material: LiquidMaterial = LiquidMaterial.FROSTED,
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(material.withGlass())
            .blur(material.blurAmount.dp)
            .shadow(
                elevation = 12.dp,
                shape = RoundedCornerShape(16.dp),
                ambientColor = Color.Black.copy(alpha = material.shadowOpacity)
            )
            .border(
                width = 1.dp,
                color = Color.White.copy(alpha = 0.2f),
                shape = RoundedCornerShape(16.dp)
            )
            .padding(16.dp)
    ) {
        content()
    }
}

/** Liquid popover with glass morphism. */
@Composable
fun LiquidPopover(
    modifier: Modifier = Modifier,
    material: LiquidMaterial = LiquidMaterial.LIQUID,
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(material.withGlass())
            .blur(material.blurAmount.dp)
            .border(
                width = 1.5.dp,
                color = Color.White.copy(alpha = 0.3f),
                shape = RoundedCornerShape(12.dp)
            )
            .shadow(
                elevation = 16.dp,
                shape = RoundedCornerShape(12.dp),
                ambientColor = Color.Black.copy(alpha = material.shadowOpacity * 1.5f)
            )
            .padding(12.dp)
    ) {
        content()
    }
}

/** Liquid surface for QR display area. */
@Composable
fun LiquidSurface(
    modifier: Modifier = Modifier,
    material: LiquidMaterial = LiquidMaterial.CLEAR,
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(material.withGlass())
            .blur(material.blurAmount.dp)
            .shadow(
                elevation = 20.dp,
                shape = RoundedCornerShape(20.dp),
                ambientColor = Color.Black.copy(alpha = material.shadowOpacity)
            )
    ) {
        content()
    }
}
