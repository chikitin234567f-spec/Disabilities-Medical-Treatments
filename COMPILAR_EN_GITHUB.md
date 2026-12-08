# Cómo generar el JAR en GitHub

Este proyecto incluye un workflow que compila con Java 25 y publica el resultado como artefacto descargable.

1. Inicia sesión o crea una cuenta en GitHub.
2. Crea un repositorio nuevo. Puede ser privado.
3. Sube **todo el contenido** de esta carpeta al repositorio (incluidos `.github` y `gradle`). No subas la carpeta contenedora, sino los archivos que están dentro de ella.
4. Abre la pestaña **Actions** del repositorio.
5. Entra en **Build mod JAR** y pulsa **Run workflow** si no se ejecutó automáticamente al subir los archivos.
6. Espera a que el trabajo termine. Si aparece un error rojo, la compilación no se completó.
7. En la ejecución correcta, baja hasta **Artifacts** y descarga `disabilities-medical-treatments-jar`.
8. Dentro del ZIP descargado estará `disabilities-medical-treatments-0.1.0.jar`.

El workflow solo genera un artefacto si Gradle compila sin errores. La compilación no equivale a una prueba dentro de Minecraft; después hay que probarlo en una instancia de Minecraft 26.3 con Fabric API y Handicap 1.7.0.
