@echo off
:: Script de compilación del módulo Java JDBC (Windows)
:: Requisitos: JDK instalado y el conector MySQL en lib/

setlocal

set SRC_DIR=src/main/java
set OUT_DIR=build/classes
set LIB_DIR=lib

if not exist "%OUT_DIR%" mkdir "%OUT_DIR%"

echo Compilando fuentes Java...
javac -d "%OUT_DIR%" -cp "%LIB_DIR%/*" "%SRC_DIR%\co\edu\biblioteca\**\*.java"

if %errorlevel% equ 0 (
    echo.
    echo Compilación exitosa. Clases en: %OUT_DIR%
) else (
    echo.
    echo ERROR: falló la compilación. Verifique que exista el conector JDBC en %LIB_DIR%.
    pause
)

endlocal
