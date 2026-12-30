# USAGE — Guía de compilación y ejecución

1. Preparación del entorno

- Instalar JDK 17 o superior (recomendado JDK 21/25).
- Instalar Android Studio o solo Android SDK. Asegúrate de tener `sdkmanager` disponible para instalar plataformas y aceptar licencias con `sdkmanager --licenses`.
- Establecer `ANDROID_SDK_ROOT` o `ANDROID_HOME` si usas la terminal: por ejemplo `export ANDROID_SDK_ROOT=/home/tuusuario/Android/Sdk`.

2. Construir desde terminal (usando Gradle wrapper)

- Desde la raíz del repo:
  - Descargar dependencias y compilar: `./gradlew assembleDebug`
  - Instalar en dispositivo/emulador: `./gradlew installDebug`
  - Ejecutar en Desktop: `./gradlew :composeApp:run`
  - Generar distribuible Desktop: `./gradlew :composeApp:createDistributable`
  - Generar JAR ejecutable universal: `./gradlew :composeApp:packageUniversalUberJar`
  - Generar Web (WasmJS): `./gradlew :composeApp:wasmJsBrowserDistribution`
  - Generar Web con compatibilidad JS: `./gradlew :composeApp:composeCompatibilityBrowserDistribution`
  - Compilar/verificar todo: `./gradlew build check`

3. Ejecutar en Android Studio

- Abrir el proyecto en Android Studio.
- Seleccionar el módulo `androidapp` o `composeApp` y presionar Run (asegurar un emulador o dispositivo).

4. Tests y lint

- Tests unitarios: `./gradlew test`
- Tests instrumentados (requiere emulador): `./gradlew connectedAndroidTest`
- Ejecutar lint: `./gradlew lint`
- Validación completa: `./gradlew clean check`

5. Solución de problemas comunes

- Errores de licencias SDK: ejecutar `sdkmanager --licenses` y aceptar.
- Falta de plataforma: instalar con `sdkmanager "platforms;android-37.2" "build-tools;37.0.0"`.
- Problemas de versión JDK: usar JDK 17 o superior.

6. Notas sobre assets

- Para ver diseños o capturas, revisar los archivos en la raíz `Designer.jpeg` y `img.png`. Pueden insertarse en la documentación con ruta relativa: `./Designer.jpeg`.


7. Estado del proyecto

- La versión **1.0.0** es la **última versión publicada** y el desarrollo está concluido.
- Consulta las [reglas de contribución](../CONTRIBUTING.md) antes de abrir un issue o PR.
