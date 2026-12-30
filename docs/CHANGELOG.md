# Changelog

Todos los cambios importantes del proyecto se documentan en este archivo.

El formato está inspirado en [Keep a Changelog](https://keepachangelog.com/es-ES/1.1.0/) y el proyecto utiliza [Versionado Semántico](https://semver.org/lang/es/).

## 1.0.0 — 2026-12-30 · Versión final

**Última versión publicada. El desarrollo del proyecto está concluido.**

### Añadido

- Soporte multiplataforma para **Android**, **Desktop JVM** y **Web** (`wasmJs` + `js` en modo compatibilidad).
- Source set `webMain` compartido con entry point e `index.html` para web.
- Release de GitHub con APK firmado, JAR ejecutable JVM universal, paquete Linux, build web y checksums.
- Tarea de Gradle `packageUniversalUberJar` para generar un JAR con runtimes nativos de Skiko para Windows, macOS y Linux.
- Build web estático (WasmJS + fallback JS) empaquetado como ZIP de release.
- Documentación de repositorio: `CONTRIBUTING.md`, `CODE_OF_CONDUCT.md`, `SECURITY.md`, `SUPPORT.md`.
- Plantillas de issues y Pull Requests, `.editorconfig`, `.gitattributes` y workflow de CI.
- Lockfiles de dependencias web en `kotlin-js-store/`.

### Cambiado

- Dependencias actualizadas: Kotlin `2.5.0`, Compose Multiplatform `1.13.0`, Material 3 `1.13.0`, AGP `9.5.3` y Gradle `9.9.4`.
- Namespace y paquetes migrados de `org.colors` a `org.christopher.colors`.
- Versión de la aplicación unificada en `1.0.0`.
- Generación de QR migrada de `qr-kit` a `qrose 1.3.1` para soportar todos los targets.
- README rediseñado con badges, descargas, capturas e instrucciones.
- `compileSdk` actualizado a Android 37.2.
- `jpackage` de Desktop corregido para generar distribuibles en Linux, Windows y macOS.

### Corregido

- Conflicto de namespace duplicado entre `androidapp` y `composeApp`.
- Conflicto de dependencias de test que rompía `./gradlew check`.
- Argumentos multilínea y comillas en la metadata de `jpackage`.
- Compatibilidad de compilación en todos los targets tras actualizar dependencias.

## 0.1.0 — Inicial

- Versión inicial del proyecto con módulo `androidapp` y recursos gráficos.
- Archivos principales añadidos: código base, `Designer.jpeg`, `img.png`.
