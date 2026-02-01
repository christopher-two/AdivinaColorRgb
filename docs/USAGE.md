USAGE — Cómo compilar y ejecutar (Linux)

1. Preparación del entorno

- Instalar JDK 11 o 17 (OpenJDK).
- Instalar Android Studio o solo Android SDK. Asegúrate de tener `sdkmanager` disponible para instalar plataformas y aceptar licencias con `sdkmanager --licenses`.
- Establecer `ANDROID_SDK_ROOT` o `ANDROID_HOME` si usas la terminal: por ejemplo `export ANDROID_SDK_ROOT=/home/tuusuario/Android/Sdk`.

2. Construir desde terminal (usando Gradle wrapper)

- Desde la raíz del repo:
  - Descargar dependencias y compilar: `./gradlew assembleDebug`
  - Instalar en dispositivo/emulador: `./gradlew installDebug`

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
- Falta de plataforma: instalar con `sdkmanager "platforms;android-<API>"`.
- Problemas de versión JDK: probar con OpenJDK 11.

6. Notas sobre assets

- Para ver diseños o capturas, revisar los archivos en la raíz `Designer.jpeg` y `img.png`. Pueden insertarse en la documentación con ruta relativa: `./Designer.jpeg`.
