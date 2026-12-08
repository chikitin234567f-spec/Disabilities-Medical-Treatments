@echo off
setlocal
where java >nul 2>nul
if errorlevel 1 (
  echo ERROR: Java no esta instalado o no esta en PATH.
  echo Instala JDK 25 y vuelve a ejecutar este archivo.
  pause
  exit /b 1
)
java -version 2>&1 | findstr /C:"25" >nul
if errorlevel 1 (
  echo ADVERTENCIA: este proyecto requiere Java 25.
  echo Comprueba que JAVA_HOME y PATH apunten al JDK 25.
  pause
  exit /b 1
)
call gradlew.bat --no-daemon build
if errorlevel 1 (
  echo.
  echo La compilacion fallo. Copia el error y envialo para corregirlo.
  pause
  exit /b 1
)
echo.
echo Compilacion terminada. Revisa la carpeta build\libs\
pause
