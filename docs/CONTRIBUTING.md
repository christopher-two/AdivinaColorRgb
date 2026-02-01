CONTRIBUTING — Cómo contribuir

1. Flujo de trabajo

- Fork + branch por funcionalidad: crear ramas con prefijo `feature/`, `fix/` o `docs/`.
- Mantener commits pequeños y descriptivos. Se recomienda Conventional Commits (opcional): `feat:`, `fix:`, `docs:`, `chore:`.

2. Preparar tu entorno

- Seguir las instrucciones en `docs/USAGE.md` para instalar dependencias, SDK y JDK.
- Ejecutar `./gradlew assembleDebug` y `./gradlew test` localmente antes de enviar PR.

3. Estilo y calidad

- Evitar cambios grandes no relacionados.
- Ejecutar `./gradlew lint` y corregir advertencias importantes.
- Añadir tests unitarios cuando sea relevante.

4. Pull Request

- Abrir PR desde tu rama con descripción clara y lotes de cambios pequeños.
- Referenciar issues si aplica.
- Incluir capturas (`Designer.jpeg`/`img.png`) o gifs cortos para cambios UI.

5. Revisión y merge

- Un revisor debe comprobar build, tests y coherencia del cambio.
- Mantener `main` limpio; usar squash o merge según política del repositorio.
