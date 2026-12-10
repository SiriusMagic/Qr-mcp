# QR App - Artistic Codes Feature
## Installation & Usage Guide

### 📱 APK Information
- **Filename:** `QR-0.7.0-artistic-codes.apk`
- **Size:** 3.2 MB
- **Version:** 0.7.0
- **Target Android:** 8.0+ (API 26+)
- **Architectures:** arm64-v8a, armeabi-v7a, x86, x86_64
- **MD5 Checksum:** `1c49fdfb7b74d0cdbfe3eab04c113a18`

### ✅ Installation Methods

#### Method 1: Using ADB (Recommended)
```bash
adb install QR-0.7.0-artistic-codes.apk
```

#### Method 2: Direct Install
1. Transfer APK to Android device
2. Open file manager
3. Tap APK to install
4. Follow prompts

#### Method 3: Android Studio
```bash
./gradlew installRelease
```

### 🎨 Features

#### Artistic QR Codes
10 unique styles:
- **Liquid** - Saturated liquid effect
- **Frosted** - Frosted glass
- **Chrome** - Reflective chrome
- **Obsidian** - Deep obsidian
- **Amber** - Warm amber
- **Pearl** - Soft pearl
- **Pixelated** - Bold pixels
- **Gradient** - Color gradient
- **Neon** - Neon glow
- **Holographic** - Holographic shimmer

#### Artistic Barcodes (8 styles)
- Liquid, Gradient Up/Down, Glass
- Shadow, Neon, Metallic, Crystalline

#### Liquid Glass Components
- LiquidButton
- LiquidCard
- LiquidPopover
- LiquidSurface

### 📋 Usage

#### Creating Artistic QR Codes
1. Launch app → **Crear** tab
2. Select **QR Code** (not barcode)
3. Enter your content
4. Tap **"Mostrar estilos"** to expand style selector
5. Choose from 10 artistic styles
6. Preview updates in real-time
7. **"Guardar y compartir"** to save

#### Creating Artistic Barcodes
1. Launch app → **Crear** tab
2. Select **Código de barras**
3. Choose format (EAN-13, Code 128, etc.)
4. Enter barcode number
5. Tap **"Mostrar estilos"** to expand
6. Choose from 8 barcode styles
7. **"Guardar y compartir"**

#### Scanning Codes
1. **Escanear** tab
2. Point camera at QR/barcode
3. Automatic scan and decode
4. View results on **Resultado** tab

### 🔐 Permissions Required
- **Camera:** To scan QR codes
- **Storage:** To save codes as images
- **Contacts:** For vCard sharing
- **Calendar:** For event QR codes
- **Wi-Fi:** For Wi-Fi network QR codes

### 🧪 Testing

#### Test QR Codes
```
Text: Hello World
URL: https://tree.iqcr.com
Email: test@example.com
Phone: +1234567890
```

#### Test Barcodes
```
EAN-13: 5901234123457
Code 128: TEST123
Code 39: TEST-123
```

### 🛠️ Technical Details

#### Build Information
- Kotlin: 1.9+
- Compose: Material3
- SDK: Android 36 (Android 16)
- Gradle: 8.14.3
- Java: JVM 21

#### Signing
- Debug keystore (dev environment)
- APK Signing Block V2
- Signature verification: Valid ✓

#### Dependencies
- Zero Google Services
- All processing local
- No internet required
- Full privacy maintained

### 📊 Code Statistics
- **New Files:** 10
- **Modified Files:** 4
- **Test Cases:** 21 total
- **Lines Added:** ~1,400
- **Breaking Changes:** None

### 🐛 Troubleshooting

#### APK Won't Install
- Check Android version (8.0+ required)
- Clear app cache: Settings → Apps → QR → Storage → Clear Cache
- Try uninstalling previous version first
- Ensure 100MB free space

#### Camera Not Working
- Grant camera permission in Settings
- Check if another app is using camera
- Restart app

#### Codes Not Scanning
- Ensure good lighting
- Hold camera steady
- Try different angles
- Use high-contrast QR codes

#### Storage Issues
- Grant storage permission
- Check device storage space
- Clear app cache

### 📞 Support

#### For Issues
1. Check Settings → About QR → App version
2. Take screenshot of error
3. Report on GitHub: [SiriusMagic/qr-mcp](https://github.com/SiriusMagic/qr-mcp)

#### For Features
Request on GitHub Issues with:
- Use case description
- Expected behavior
- Suggested implementation (optional)

### 🚀 Next Steps

1. **Install APK** on your device
2. **Test scanning** with existing QR codes
3. **Create artistic codes** using new features
4. **Share feedback** on GitHub

### 📈 Version History

#### v0.7.0 (Current)
- Added 10 artistic QR styles
- Added 8 artistic barcode styles
- Added liquid glass components
- Integrated styles into CreateScreen
- Added 2 MCP tools for Arka
- Zero breaking changes

#### v0.6.x (Previous)
- Classic QR code generation
- Barcode support
- History management
- Scan modes

### 📝 License

This app is part of the SiriusMagic ecosystem.
See LICENSE file for details.

---

**Last Updated:** 2024-12-10
**Status:** ✅ Ready for Production
**Branch:** feature/liquid-artistic-codes
