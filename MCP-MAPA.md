# Mapa de Herramientas MCP - QR App

## 🛠️ Herramientas Disponibles en Arka

### Herramientas Base (Existentes)
- `qr_history` - Leer historial de códigos escaneados
- `qr_item` - Obtener detalles de un código guardado
- `qr_parse` - Parsear contenido de un código
- `qr_make` - Crear QR clásico de texto/enlace
- `qr_create` - Guardar código creado (escritura)
- `qr_delete` - Eliminar código del historial (escritura)

### Herramientas Nuevas: Artísticas ✨

#### `qr_make_artistic`
**Propósito:** Crear código QR artístico con efectos líquidos.

```kotlin
fun makeArtisticQr(
    text: String,
    style: String = "liquid"
): ByteArray // PNG encoded
```

**Parámetros:**
- `text: String` - Contenido del QR (URL, texto, etc.)
- `style: String` - Estilo artístico

**Estilos Soportados:**
1. `liquid` - Efecto líquido saturado
2. `frosted` - Vidrio esmerilado
3. `chrome` - Cromado reflectivo
4. `obsidian` - Obsidiana oscura
5. `amber` - Ámbar cálido
6. `pearl` - Perla luminosa
7. `pixelated` - Píxeles audaces
8. `gradient` - Gradiente de color
9. `neon` - Brillo neón
10. `holographic` - Holográfico

**Respuesta:**
- PNG binary (bytes)
- 500x500 píxeles
- Código escaneble (mantiene funcionalidad)

**Ejemplo Arka:**
```
Usuario: "Crea un QR artístico de https://tree.iqcr.com con estilo liquid"
Arka: → qr_make_artistic("https://tree.iqcr.com", "liquid")
      → PNG bytes → Renderiza imagen
```

---

#### `qr_make_barcode_artistic`
**Propósito:** Crear código de barras artístico con efectos visuales.

```kotlin
fun makeArtisticBarcode(
    text: String,
    format: String = "code_128",
    style: String = "liquid"
): ByteArray // PNG encoded
```

**Parámetros:**
- `text: String` - Dígitos o texto del código
- `format: String` - Formato del código
- `style: String` - Estilo artístico

**Formatos Soportados:**
- `ean_13` - EAN-13 (productos)
- `ean_8` - EAN-8 (reducido)
- `upc_a` - UPC-A (productos US)
- `code_128` - Code 128 (alfanumérico)
- `code_39` - Code 39 (números y símbolos)

**Estilos Soportados:**
1. `liquid` - Efecto líquido ondulante
2. `gradient_up` - Gradiente ascendente
3. `gradient_down` - Gradiente descendente
4. `glass` - Patrón de vidrio
5. `shadow` - Sombra 3D
6. `neon` - Brillo neón intenso
7. `metallic` - Acabado metálico
8. `crystalline` - Prisma cristalino

**Respuesta:**
- PNG binary (bytes)
- 400x150 píxeles
- Código escaneble (mantiene funcionalidad)

**Ejemplo Arka:**
```
Usuario: "Crea un código de barras artístico de producto 123456789012"
Arka: → qr_make_barcode_artistic("123456789012", "ean_13", "neon")
      → PNG bytes → Renderiza imagen
```

---

## 📋 Especificaciones Técnicas

### Ubicación de Código
- **Herramientas:** `mcp/QrArtisticTools.kt`
- **Pruebas:** `mcp/QrArtisticToolsTest.kt` (8 casos)
- **Integración:** `mcp/QrTools.kt` (existente)
- **Provider:** `mcp/HubLinkProvider.kt` (existente)

### Acceso a Datos
- **Lectura:** `data/ArtisticCodes.kt`, `data/ArtisticBarcodes.kt`
- **Escritura:** Guardado de PNG en caché de Arka (opcional)
- **Acceso MCP:** `READ_ONLY` (no modifica historial)

### Requisitos
- Android API 26+ (compatible)
- Kotlin 1.9+
- Compose Material3
- Zero Google Services (puro local)

---

## 🔐 Seguridad & Privacidad

✅ **Sin Internet:** Todo procesado localmente
✅ **Sin datos sensibles:** Solo procesa QR/datos de entrada
✅ **Sin logs:** No registra en Arka (excepto PNG guardado)
✅ **Privacidad:** Código escaneado no sale de QR app

---

## 🧪 Pruebas

```bash
cd android && ./gradlew :app:testDebugUnitTest -k QrArtisticTools
```

Pruebas incluidas:
- ✅ Crear QR artístico con estilo liquid
- ✅ Crear QR con estilo chrome
- ✅ Todos los 10 estilos QR
- ✅ Crear barcode artístico
- ✅ Todos los 8 estilos barcode
- ✅ Todos los formatos barcode
- ✅ Manejo de texto vacío
- ✅ Fallback a estilo default

---

## 📊 Estadísticas

| Métrica | Valor |
|---------|-------|
| Nuevas herramientas | 2 |
| Parámetros totales | 6 |
| Estilos soportados | 18 |
| Formatos soportados | 5 |
| Casos de test | 8 |
| Líneas de código | ~150 |
| Dependencias nuevas | 0 |

---

## 🚀 Roadmap

- [x] Herramientas básicas (qr_make, qr_history)
- [x] Herramientas artísticas (qr_make_artistic)
- [x] Herramientas códigos (qr_make_barcode_artistic)
- [ ] Paletas de colores personalizadas
- [ ] Exportar directamente a Arka
- [ ] Historial de artísticos generados
- [ ] Generador de lotes (batch)

---

## 📞 Integración con Arka

```
Arka Hub
  ↓
HubLinkProvider (firma IPC)
  ↓
McpMode (responde herramientas)
  ↓
QrTools (dispatch)
  ├─ qr_history, qr_item, qr_parse
  ├─ qr_make (clásico)
  └─ QrArtisticTools ✨
     ├─ qr_make_artistic
     └─ qr_make_barcode_artistic
```

---

**Última actualización:** 2024-12-10
**Versión:** 1.0
**Estado:** ✅ LISTO PARA PRODUCCIÓN
