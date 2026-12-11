# QR (lector y creador de códigos MCP): reglas para agentes

- Lee `ARQUITECTURA.md` (y, para los Ajustes compartidos, la sección «Ajustes compartidos de la familia» de `ARQUITECTURA.md` en Arka, `gateway-hub-mcp`) y abre solo los archivos que necesites.
- Pruebas: `cd android && ./gradlew :app:testDebugUnitTest :app:lintDebug :app:assembleRelease` (debe pasar todo).
  Nunca desactives ni saltes una prueba. Lint sin avisos nuevos.
- Cada versión: sube `versionCode` y `versionName`, copia el APK a `android/QR-<versión>.apk` (borra el anterior)
  y anótalo en `CHANGELOG.md`.
- Reglas puras (qué contiene un código, construirlo, avisos de enlaces, historial, leer y dibujar códigos, PNG) en `data/`,
  sin Android y con pruebas. Las pantallas solo pintan y avisan. Todo lo que abre otra app vive en `Openers.kt`.
- Leer códigos es en el teléfono (ZXing): sin internet ni servicios de Google. Los fotogramas de la cámara no se guardan.
- Seguridad: solo `http(s)` es enlace. Nada se abre solo ni por MCP: el usuario toca, y un enlace con avisos pide
  confirmar. Las contraseñas de Wi‑Fi no salen por MCP ni en el resumen de Inicio.
- Contactos: solo se lee el que la persona elige en el selector de Android, solo para «Compartir un contacto»; nunca va
  al historial, a internet ni por MCP. Compartir pregunta antes; guardar uno escaneado pide confirmar y abre el formulario
  de Android. La tarjeta «Arbolito» nunca tapa el QR y se comprueba leyéndola (`ArtCard.verify`); si falla, QR clásico.
- Privacidad: historial y ajustes viven solo en el teléfono (fuera de copias). Nada sale salvo a Arka por IPC firmado (`familia` › hub, `FAMILIA.md` §3) con el interruptor que la persona enciende; sin permiso de internet.
- Cada herramienta MCP nueva lleva su prueba en `McpTest`: lista de herramientas, llamada correcta, argumentos malos y
  «no encontrado». Las que cambian algo exigen acceso de escritura (`READ_ONLY` si no).
- Prohibido: `eval`, motores de scripts, SQL concatenado.
- Firma: la de depuración del entorno, igual que el resto de la familia.
- Cada función nueva llega con **su herramienta MCP y su intención en Arka** (o el motivo de no tenerla), con su motivo escrito (el mapa `MCP-MAPA.md` y `FAMILIA.md` vivían en Inicio, que ya no existe).
