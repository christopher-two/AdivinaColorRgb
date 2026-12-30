<div align="center">

<img src="Designer.jpeg" alt="Logo de Adivina Color RGB" width="170" />

# 🎨 Adivina Color RGB

**Pon a prueba tu percepción del color: observa el color objetivo y trata de reproducirlo con sus valores RGB.**

[![Kotlin](https://img.shields.io/badge/Kotlin-2.5.0-7F52FF?logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Compose Multiplatform](https://img.shields.io/badge/Compose%20Multiplatform-1.13.0-4285F4?logo=jetpackcompose&logoColor=white)](https://www.jetbrains.com/lp/compose-multiplatform/)
[![Platforms](https://img.shields.io/badge/Platforms-Android%20%7C%20Desktop%20%7C%20Web-3DDC84?logo=android&logoColor=white)](#-plataformas)
[![Release](https://img.shields.io/github/v/release/christopher-two/AdivinaColorRgb?label=release&color=blueviolet)](https://github.com/christopher-two/AdivinaColorRgb/releases/latest)
[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](LICENSE)

[🌐 Jugar en web](https://christopher-two.github.io/AdivinaColorRgb/) · [📦 Descargar v1.0.0](https://github.com/christopher-two/AdivinaColorRgb/releases/latest) · [📖 Documentación](docs/USAGE.md)

</div>

---

> [!IMPORTANT]
> **Versión final — desarrollo concluido.**
>
> La versión **v1.0.0** es la **última versión que se publicará** de Adivina Color RGB. El proyecto queda cerrado y en modo archivo; no habrá nuevas versiones ni funcionalidades.

---

## 📋 Descripción

**Adivina Color RGB** es un mini juego desarrollado con **Kotlin Multiplatform** y **Compose Multiplatform**. La aplicación genera un color objetivo aleatorio y reta al jugador a reproducirlo ajustando los tres canales RGB. Al comprobar la jugada se muestra un porcentaje de precisión y los valores RGB del color objetivo.

## ✨ Características

- 🎲 **Color objetivo aleatorio:** genera un nuevo color para adivinar con un solo clic.
- 🎚️ **Controles RGB:** tres campos numéricos personalizados para rojo, verde y azul.
- 📊 **Precisión instantánea:** calcula el porcentaje de acierto frente al color objetivo.
- 🌗 **Contraste adaptable:** textos, bordes y botones cambian automáticamente para mantener la legibilidad sobre cualquier color de fondo.
- 📱 **Multiplataforma:** una única base de código para Android, Desktop JVM y Web.
- 🔗 **QR integrado:** enlace directo al repositorio del proyecto desde la propia app.

## 🖼️ Captura de pantalla

<p align="center">
  <img src="img.png" alt="Captura de pantalla de Adivina Color RGB" width="720" />
</p>

## 🌍 Plataformas

| Plataforma | Estado | Tecnología | Artefacto |
| --- | :---: | --- | --- |
| **Android** | ✅ | Compose Multiplatform + Android SDK | APK firmado |
| **Desktop JVM** | ✅ | Compose Multiplatform Desktop | JAR ejecutable + empaquetado Linux |
| **Web** | ✅ | Kotlin/WasmJS + fallback Kotlin/JS | Demo online + ZIP estático |
| **iOS** | ❌ | No incluido | — |

## 📥 Descargas — Release v1.0.0

Todos los artefactos están disponibles en la página de **[GitHub Releases](https://github.com/christopher-two/AdivinaColorRgb/releases/latest)**:

| Archivo | Plataforma | Descripción |
| --- | --- | --- |
| `AdivinaColorRGB-1.0.0-android.apk` | Android 13+ | APK de release firmado, listo para instalar |
| `AdivinaColorRGB-1.0.0-desktop.jar` | JVM (Windows / macOS / Linux) | JAR ejecutable universal (requiere Java 17+) |
| `AdivinaColorRGB-1.0.0-linux-x64.tar.gz` | Linux x64 | Aplicación de escritorio con runtime incluido |
| `AdivinaColorRGB-1.0.0-web.zip` | Web | Build estático (Wasm + fallback JS) para servir con cualquier servidor |
| `SHA256SUMS.txt` | — | Checksums de verificación de los artefactos |

### Instalación rápida

```bash
# Android: activa "Instalar apps desconocidas" e instala el APK
adb install AdivinaColorRGB-1.0.0-android.apk

# Desktop JVM (requiere Java 17 o superior)
java -jar AdivinaColorRGB-1.0.0-desktop.jar

# Linux x64 con runtime incluido
tar -xzf AdivinaColorRGB-1.0.0-linux-x64.tar.gz
./AdivinaElColor/bin/AdivinaElColor

# Web: descomprime y sirve la carpeta con cualquier servidor estático
unzip AdivinaColorRGB-1.0.0-web.zip -d web
python3 -m http.server 8080 --directory web
```

## 🚀 Compilar desde el código fuente

### Requisitos

- JDK 17 o superior (recomendado JDK 21/25)
- Android SDK con la plataforma **37.2** y build-tools **37.0.0**
- Node.js (solo para los targets web)
- Gradle Wrapper incluido en el repositorio

### Comandos principales

```bash
# Compilar y verificar todo (Android + Desktop + Web)
./gradlew build

# Android
./gradlew :androidapp:assembleDebug
./gradlew :androidapp:assembleRelease

# Desktop
./gradlew :composeApp:run
./gradlew :composeApp:createDistributable
./gradlew :composeApp:packageUberJarForCurrentOS
./gradlew :composeApp:packageUniversalUberJar

# Web
./gradlew :composeApp:wasmJsBrowserDistribution
./gradlew :composeApp:jsBrowserDistribution
./gradlew :composeApp:composeCompatibilityBrowserDistribution
```

> En Windows usa `gradlew.bat` en lugar de `./gradlew`.

## 🧱 Arquitectura y tecnologías

- **Kotlin Multiplatform 2.5.0** y **Compose Multiplatform 1.13.0**.
- **MVI (Model–View–Intent)** sin dependencias externas: `ColorsState`, `ColorsAction`, `ColorsViewModel` con `StateFlow` y una UI stateless.
- Código común en `composeApp/src/commonMain`; entry points específicos por plataforma en `androidMain`, `desktopMain` y `webMain`.
- Módulos:
  - `composeApp`: módulo KMP compartido (UI, lógica, recursos y targets Android/Desktop/Web).
  - `androidapp`: aplicación Android (actividad, tema y recursos nativos).
- Librerías destacadas: `qrose` (generación de QR multiplataforma), AndroidX Lifecycle, Material 3.

```text
AdivinaColorRgb/
├── androidapp/                        # App Android (MainActivity, tema, recursos)
├── composeApp/
│   ├── src/commonMain/                # UI y lógica compartida (MVI)
│   ├── src/desktopMain/               # Entry point Desktop JVM
│   ├── src/webMain/                   # Entry point y HTML para WasmJS/JS
│   └── build.gradle.kts               # Targets y empaquetado multiplataforma
├── docs/                              # Guía de uso y changelog
├── gradle/libs.versions.toml          # Catálogo de versiones
├── CONTRIBUTING.md                    # Reglas de contribución
├── CODE_OF_CONDUCT.md                 # Código de conducta
├── SECURITY.md                        # Política de seguridad
└── LICENSE                            # Apache License 2.0
```

## 📚 Documentación

- [Guía de uso y compilación](docs/USAGE.md)
- [Guía de contribución](CONTRIBUTING.md)
- [Código de conducta](CODE_OF_CONDUCT.md)
- [Política de seguridad](SECURITY.md)
- [Historial de cambios](docs/CHANGELOG.md)

## 🤝 Contribuciones

El desarrollo está **concluido** y no se aceptan nuevas funcionalidades. Los reportes de errores y las correcciones de documentación son bienvenidos siguiendo las reglas de [CONTRIBUTING.md](CONTRIBUTING.md) y el [Código de Conducta](CODE_OF_CONDUCT.md).

## 📄 Licencia

Este proyecto está distribuido bajo la **Apache License 2.0**. Consulta el archivo [LICENSE](LICENSE) para más información.

<div align="center">

Hecho con ❤️ por [Christopher](https://github.com/christopher-two)

</div>
