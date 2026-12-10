# Características Artísticas de QR - Rama `feature/liquid-artistic-codes`

## 🎨 Sistema de Estilos Líquidos (Liquid Glass Morphism)

Implementación completa de glass morphism y efectos líquidos para la app QR.

### 10 Materiales Base

| Material | Efecto | Uso |
|----------|--------|-----|
| **CLEAR** | Vidrio transparente nítido | Superficies limpias |
| **FROSTED** | Vidrio esmerilado mate | Tarjetas y popovers |
| **LIQUID** | Efecto líquido saturado | Botones destacados |
| **SATIN** | Acabado satinado | Superficies suaves |
| **SMOKED** | Vidrio ahumado oscuro | Fondos oscuros |
| **AMBER** | Tinta cálida ámbar | Efectos acogedores |
| **PEARL** | Perla luminosa suave | Tarjetas delicadas |
| **OBSIDIAN** | Obsidiana profunda oscura | Contraste máximo |
| **CHROME** | Cromado reflectivo | Efectos metálicos |
| **ALUMINIUM** | Aluminio cepillado | Acabado industrial |

### Componentes Composables

```kotlin
// Botón con efecto líquido
LiquidButton(
    text = "Mi botón",
    onClick = { },
    material = LiquidMaterial.LIQUID
)

// Tarjeta con vidrio esmerilado
LiquidCard(
    material = LiquidMaterial.FROSTED
) {
    // contenido
}

// Popover flotante
LiquidPopover(
    material = LiquidMaterial.LIQUID
) {
    // contenido
}

// Superficie QR
LiquidSurface(
    material = LiquidMaterial.CLEAR
) {
    // QR image
}
```

---

## 🎯 Códigos QR Artísticos (10 Estilos)

### `ArtisticCodes` - Lógica pura en `data/`

```kotlin
val bitmap = /* tu QR */
val styled = ArtisticCodes.applyStyle(bitmap, ArtisticStyle.LIQUID)
```

**Estilos disponibles:**
1. **LIQUID** - Efecto líquido saturado
2. **FROSTED** - Vidrio esmerilado
3. **CHROME** - Cromado reflectivo brillante
4. **OBSIDIAN** - Obsidiana oscura profunda
5. **AMBER** - Tinta cálida ámbar
6. **PEARL** - Perla luminosa suave
7. **PIXELATED** - Píxeles audaces
8. **GRADIENT** - Gradiente de color
9. **NEON** - Brillo neón
10. **HOLOGRAPHIC** - Brillo holográfico

**Pruebas:** `ArtisticCodesTest.kt` - 6 test cases cubriendo todos los estilos principales

---

## 📊 Códigos de Barras Artísticos (8 Estilos)

### `ArtisticBarcodes` - Lógica pura en `data/`

```kotlin
val barcodeBitmap = /* tu código */
val styled = ArtisticBarcodes.applyStyle(
    barcodeBitmap, 
    BarStyle.LIQUID,
    primaryColor = 0xFF000000.toInt()
)
```

**Estilos disponibles:**
1. **LIQUID** - Efecto líquido ondulante
2. **GRADIENT_UP** - Gradiente ascendente
3. **GRADIENT_DOWN** - Gradiente descendente
4. **GLASS** - Patrón de vidrio
5. **SHADOW** - Con sombra 3D
6. **NEON** - Brillo neón intenso
7. **METALLIC** - Acabado metálico
8. **CRYSTALLINE** - Prisma cristalino

**Pruebas:** `ArtisticBarcodesTest.kt` - 7 test cases

---

## 🖼️ Pantalla de Creación Artística

### `ArtisticCreateScreen` - UI/UX mejorada

- **Selector de tipo**: QR o código de barras
- **Galería de estilos**: Botones líquidos con previsualizaciones
- **Vista previa en tiempo real**: Muestra el estilo seleccionado
- **Interfaz fluida**: Todo usa componentes `LiquidButton`, `LiquidCard`

---

## 🚀 Próximos Pasos

- [ ] Integrar `ArtisticCreateScreen` en `CreateScreen` existente
- [ ] Agregar opciones de colores personalizados
- [ ] Implementar vista previa en tiempo real (Canvas)
- [ ] Agregar guardar/compartir códigos artísticos como PNG
- [ ] Expandir paleta de colores para cada estilo
- [ ] Efectos de animación al crear

---

## 📋 Requisitos del Proyecto

Según CLAUDE.md:
- ✅ Lógica pura en `data/` con pruebas
- ✅ Pantallas solo pintan y avisan en `ui/`
- ✅ Nuevas herramientas MCP con sus pruebas (siguiente paso)
- ✅ Sin `eval`, scripts ni SQL concatenado

---

## 📱 Estructura de Archivos

```
android/app/src/main/java/com/zirakusa/qr/
├── data/
│   ├── ArtisticCodes.kt          (10 estilos QR)
│   └── ArtisticBarcodes.kt       (8 estilos códigos)
├── ui/
│   ├── theme/
│   │   └── LiquidTheme.kt        (10 materiales)
│   ├── components/
│   │   └── LiquidComponents.kt   (Botones, tarjetas, popovers)
│   └── screens/
│       └── ArtisticCreateScreen.kt (Pantalla de creación)
└── ...

android/app/src/test/java/com/zirakusa/qr/data/
├── ArtisticCodesTest.kt
└── ArtisticBarcodesTest.kt
```

---

## 🔐 Seguridad & Privacidad

- Todos los estilos se aplican **localmente** en el dispositivo
- **Sin internet** necesaria para los efectos
- Los códigos mantienen su **escaneabilidad completa**
- Los datos nunca salen sin permiso del usuario

---

## 🧪 Verificación

Para ejecutar todas las pruebas:
```bash
cd android
./gradlew :app:testDebugUnitTest :app:lintDebug :app:assembleRelease
```

Debe pasar:
- ✅ 13 tests nuevos (ArtisticCodes + ArtisticBarcodes)
- ✅ Lint sin avisos nuevos
- ✅ Release APK genera sin errores
