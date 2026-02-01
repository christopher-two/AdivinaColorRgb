# Adivina Color Rgb

![Icono de la aplicación](Designer.jpeg)

## Descarga:
[Descarga drive](https://drive.google.com/file/d/1s-wpo0m1yQT18gdxzD_kTtU1IA3_hryG/view?usp=sharing)

## Descripción

**Adivina Color Rgb** es un mini juego desarrollado con **Compose Multiplatform** que reta al usuario a
adivinar un color aleatorio mediante la modificación de sus valores RGB. La aplicación genera un
color objetivo aleatorio, el usuario intenta reproducirlo ajustando tres campos de entrada para cada
componente RGB, y luego se le indica qué tan cerca estuvo de acertar, mostrando un porcentaje de
coincidencia.

## Características

- **Generación de color aleatorio:** Al presionar el botón "Generar Color", se selecciona un color
  objetivo de forma aleatoria.
- **Adivinanza del color:** El usuario ajusta los valores de rojo, verde y azul mediante TextFields
  personalizados.
- **Retroalimentación:** Se calcula y muestra un porcentaje que indica qué tan cercano está el color
  armado por el usuario al color objetivo.
- **Interfaz adaptativa:** Los TextFields se adaptan visualmente (colores de borde, texto y
  placeholder) para mantener la legibilidad según el color de fondo.

## Captura de pantalla

[![Captura de pantalla de la aplicación](img.png)](https://www.youtube.com/shorts/kklX28G9BRU)

## Tecnologías utilizadas

- **Kotlin**
- **Compose Multiplatform**
- **Desktop / Android (módulos)**

## Estado

- Estado actual: proyecto con módulos para desktop y Android (revisar carpeta `androidapp` y `composeApp`).
- Licencia: ver archivo `LICENSE` en la raíz.

## Requisitos (desarrollador)

- OpenJDK 11 o 17 (recomendado).
- Android Studio (Arctic Fox o posterior) o IntelliJ IDEA para desarrollo Desktop.
- Android SDK (si vas a construir el módulo Android).
- Gradle wrapper incluido en el repositorio (no es necesario instalar Gradle globalmente).
- Emulador o dispositivo con depuración USB para pruebas instrumentadas.

> Nota: si deseas valores exactos de `minSdk`/`targetSdk` para el módulo Android puedo extraerlos del archivo `androidapp/build.gradle.kts` y pegarlos aquí.

## Comandos rápidos (desde la raíz del repo)

- Descargar dependencias y compilar módulo debug: `./gradlew assembleDebug`
- Instalar en dispositivo/emulador conectado (módulo Android): `./gradlew installDebug`
- Ejecutar tests unitarios: `./gradlew test`
- Ejecutar lint (Android Lint): `./gradlew lint`
- Ejecutar pruebas instrumentadas (requiere emulador): `./gradlew connectedAndroidTest`
- Validación completa (clean + build + tests + lint): `./gradlew clean check`

## Abrir en Android Studio / IntelliJ

1. Abrir Android Studio o IntelliJ IDEA.
2. Seleccionar "Open an existing project" y elegir la carpeta raíz del repositorio.
3. Esperar a que Gradle sincronice, luego seleccionar el módulo apropiado (`androidapp` para Android o `composeApp`/desktop para escritorio) y ejecutar.

## Estructura importante

- `androidapp/` — módulo Android.
- `composeApp/` — módulo Compose Multiplatform / Desktop.
- `LICENSE` — licencia del proyecto.
- `Designer.jpeg`, `img.png` — imágenes de diseño / captura incluidas en la raíz.

## Docs

Se ha añadido documentación adicional en la carpeta `docs/`. Contiene guías de uso, contribución y changelog:

- `docs/USAGE.md` — instrucciones detalladas para compilar y ejecutar en Linux.
- `docs/CONTRIBUTING.md` — guía para contribuir al proyecto.
- `docs/CHANGELOG.md` — historial de cambios y versión inicial.

## Contribuir

Lee `docs/CONTRIBUTING.md` para instrucciones de contribución, estilo y flujo de PR.

## Contacto

Si deseas agregar un contacto o enlace a tu perfil de GitHub, indícalo y lo añado aquí.
