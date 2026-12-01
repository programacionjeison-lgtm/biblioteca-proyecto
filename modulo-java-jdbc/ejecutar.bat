@echo off
:: Script de ejecución de la prueba CRUD (Windows)
:: Requisitos: compilar.bat ejecutado previamente y MySQL corriendo

setlocal

set OUT_DIR=build/classes
set LIB_DIR=lib
set RES_DIR=src/main/resources

echo Ejecutando PruebaCrudLibro...
java -cp "%OUT_DIR%;%LIB_DIR%/*;%RES_DIR%" co.edu.biblioteca.prueba.PruebaCrudLibro

if %errorlevel% neq 0 (
    echo.
    echo ERROR: falló la ejecución. Verifique la conexión a MySQL en bd.properties.
    pause
)

endlocal
