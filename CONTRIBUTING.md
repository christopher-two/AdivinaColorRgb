# Contribuir en Adivina Color RGB

¡Gracias por tu interés en el proyecto! Antes de contribuir, ten en cuenta que **el desarrollo está concluido** y que la versión **v1.0.0** es la última versión que se publicará.

## Estado del proyecto

- No se aceptan nuevas funcionalidades ni cambios importantes de diseño.
- Se aceptan reportes de errores, correcciones de documentación y mejoras menores de calidad.
- El mantenedor puede rechazar cualquier contribución que no encaje con el estado final del proyecto.

## Reglas generales

1. **Sé respetuoso:** sigue el [Código de Conducta](CODE_OF_CONDUCT.md).
2. **Abre un issue antes de un PR** para errores o cambios que requieran discusión.
3. **Un cambio por PR:** mantén los pull requests pequeños, enfocados y fáciles de revisar.
4. **No incluyas secretos:** nunca subas claves, keystores, tokens ni archivos de configuración locales.
5. **Respeta la licencia:** todas las contribuciones se realizan bajo la Apache License 2.0 del proyecto.

## Flujo de trabajo

1. Haz un fork del repositorio.
2. Crea una rama desde `master` con un prefijo descriptivo:
   - `fix/` para correcciones
   - `docs/` para documentación
   - `chore/` para tareas de mantenimiento
3. Realiza commits pequeños y descriptivos. Se recomienda [Conventional Commits](https://www.conventionalcommits.org/):
   - `fix: ...`
   - `docs: ...`
   - `chore: ...`
4. Ejecuta la validación local antes de abrir el PR.
5. Abre el Pull Request completando la plantilla y vinculando el issue correspondiente.

## Entorno de desarrollo

Requisitos:

- JDK 17 o superior (recomendado JDK 21/25).
- Android SDK con la plataforma **37.2** y build-tools **37.0.0**.
- Node.js para compilar los targets web.
- No es necesario instalar Gradle: usa el wrapper incluido.

Consulta [docs/USAGE.md](docs/USAGE.md) para instrucciones detalladas por plataforma.

## Estilo de código

- Sigue el estilo oficial de Kotlin (`kotlin.code.style=official`).
- Indentación de 4 espacios en Kotlin y Gradle Kotlin DSL; 2 espacios en YAML.
- Paquetes bajo `org.christopher.colors`.
- Mantén la arquitectura MVI: el estado en `ColorsState`, las intenciones en `ColorsAction` y la lógica en `ColorsViewModel`.
- Evita dependencias nuevas salvo que sean estrictamente necesarias y soporten todos los targets (Android, Desktop JVM, WasmJS y JS).
- No uses APIs específicas de plataforma en `commonMain`.

## Pruebas y verificación

Antes de enviar un PR ejecuta:

```bash
./gradlew build check
```

Y, si tocaste el empaquetado o los targets web:

```bash
./gradlew :composeApp:composeCompatibilityBrowserDistribution
./gradlew :composeApp:createDistributable
./gradlew :composeApp:packageUberJarForCurrentOS
```

Para cambios de UI, adjunta una captura de pantalla en el PR.

## Pull Requests

- Completa la plantilla de PR.
- Explica qué problema resuelve y cómo se probó.
- Mantén el título claro y en formato Conventional Commits.
- Verifica que el build y el lint pasan.
- No incrementes la versión ni crees tags/releases: eso corresponde al mantenedor.

## Issues

- Usa las plantillas disponibles en `.github/ISSUE_TEMPLATE/`.
- Incluye versión de la app, plataforma y pasos para reproducir el problema.
- Para vulnerabilidades, sigue [SECURITY.md](SECURITY.md) y no abras un issue público.

## Licencia

Al contribuir aceptas que tu contribución se distribuya bajo la licencia **Apache License 2.0** incluida en [LICENSE](LICENSE).
