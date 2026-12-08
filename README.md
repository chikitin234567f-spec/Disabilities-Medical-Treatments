# Disabilities: Medical Treatments — prototipo 0.1.0

Addon independiente para Fabric / Minecraft 26.3 y Handicap Fabric 1.7.0.

## Contenido
- 67 objetos asociados a los IDs del enum `com.handicap.Handicap` del JAR 1.7.0.
- 67 recetas de fabricación con ingredientes temáticos.
- Modelos de objeto y nombres en español e inglés.
- Cada objeto intenta retirar únicamente su handicap asociado mediante `HandicapManager.remove(player, handicap, true)`.
- El JAR original de Handicap se usa solo como dependencia de compilación en `libs/`; no reemplaza el mod original.

## Importante
Es una mecánica ficticia de juego: no significa que las condiciones médicas reales tengan cura. Algunas requieren manejo, apoyo o adaptaciones, no una cura.

## Requisitos
- Minecraft 26.3
- Fabric Loader 0.19.5
- Fabric API 0.163.0+26.3
- Java 25 para compilar
- Handicap Fabric 1.7.0 (el JAR incluido se usa como dependencia de compilación)

## Generar el JAR
La forma preparada para este proyecto es GitHub Actions. Sigue los pasos de `COMPILAR_EN_GITHUB.md`. El workflow compila con Java 25 y sube el JAR como artefacto descargable. También se incluye `gradlew.bat` para compilar localmente en Windows con Java 25 instalado.

**Estado:** código y recursos preparados; la compilación y las pruebas dentro del juego aún están pendientes. No se debe instalar como si ya estuviera validado.
