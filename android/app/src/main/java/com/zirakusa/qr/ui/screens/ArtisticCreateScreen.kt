package com.zirakusa.qr.ui.screens

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zirakusa.qr.data.ArtisticStyle
import com.zirakusa.qr.data.BarStyle
import com.zirakusa.qr.ui.components.LiquidButton
import com.zirakusa.qr.ui.components.LiquidCard
import com.zirakusa.qr.ui.theme.LiquidMaterial
import com.zirakusa.qr.ui.theme.QrColors

/** Screen for creating artistic QR codes and barcodes. */
@Composable
fun ArtisticCreateScreen(
    modifier: Modifier = Modifier,
    onQrCreate: (ArtisticStyle) -> Unit = {},
    onBarcodeCreate: (BarStyle) -> Unit = {}
) {
    var selectedQrStyle by remember { mutableStateOf(ArtisticStyle.LIQUID) }
    var selectedBarStyle by remember { mutableStateOf(BarStyle.LIQUID) }
    var codeType by remember { mutableStateOf("qr") } // "qr" or "barcode"

    Column(
        modifier = modifier.padding(16.dp)
    ) {
        // Header
        LiquidCard(
            material = LiquidMaterial.FROSTED,
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    "Crear código artístico",
                    fontSize = 20.sp,
                    color = QrColors.Text
                )
                Text(
                    "Selecciona un estilo líquido",
                    fontSize = 12.sp,
                    color = QrColors.Muted
                )
            }
        }

        // Type selector
        Row(
            modifier = Modifier
                .padding(bottom = 16.dp)
                .horizontalScroll(rememberScrollState())
        ) {
            LiquidButton(
                text = "QR",
                onClick = { codeType = "qr" },
                material = if (codeType == "qr") LiquidMaterial.LIQUID else LiquidMaterial.FROSTED,
                modifier = Modifier.padding(end = 8.dp)
            )
            LiquidButton(
                text = "Código de barras",
                onClick = { codeType = "barcode" },
                material = if (codeType == "barcode") LiquidMaterial.LIQUID else LiquidMaterial.FROSTED
            )
        }

        // QR Style selector
        if (codeType == "qr") {
            Text(
                "Estilos de QR",
                fontSize = 16.sp,
                color = QrColors.Text,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Row(
                modifier = Modifier
                    .padding(bottom = 16.dp)
                    .horizontalScroll(rememberScrollState())
            ) {
                ArtisticStyle.values().forEach { style ->
                    LiquidButton(
                        text = style.name,
                        onClick = {
                            selectedQrStyle = style
                            onQrCreate(style)
                        },
                        material = if (selectedQrStyle == style) LiquidMaterial.LIQUID else LiquidMaterial.FROSTED,
                        modifier = Modifier.padding(end = 8.dp)
                    )
                }
            }

            // Preview area
            LiquidCard(
                material = LiquidMaterial.CLEAR,
                modifier = Modifier
                    .padding(vertical = 16.dp)
                    .size(250.dp)
            ) {
                Box(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "Vista previa: ${selectedQrStyle.name}",
                        fontSize = 14.sp,
                        color = QrColors.Text
                    )
                }
            }
        }

        // Barcode Style selector
        if (codeType == "barcode") {
            Text(
                "Estilos de código de barras",
                fontSize = 16.sp,
                color = QrColors.Text,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Row(
                modifier = Modifier
                    .padding(bottom = 16.dp)
                    .horizontalScroll(rememberScrollState())
            ) {
                BarStyle.values().forEach { style ->
                    LiquidButton(
                        text = style.name,
                        onClick = {
                            selectedBarStyle = style
                            onBarcodeCreate(style)
                        },
                        material = if (selectedBarStyle == style) LiquidMaterial.LIQUID else LiquidMaterial.FROSTED,
                        modifier = Modifier.padding(end = 8.dp)
                    )
                }
            }

            // Preview area
            LiquidCard(
                material = LiquidMaterial.CLEAR,
                modifier = Modifier.padding(vertical = 16.dp)
            ) {
                Box(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "Vista previa: ${selectedBarStyle.name}",
                        fontSize = 14.sp,
                        color = QrColors.Text
                    )
                }
            }
        }

        // Create button
        LiquidButton(
            text = "Crear código artístico",
            onClick = {
                if (codeType == "qr") onQrCreate(selectedQrStyle)
                else onBarcodeCreate(selectedBarStyle)
            },
            material = LiquidMaterial.LIQUID,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}
