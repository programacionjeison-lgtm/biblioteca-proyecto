@echo off
:: Script de compilación del módulo Java Web (Windows)
:: Requisitos: JDK instalado, servlet-api.jar y mysql-connector-j en lib/

setlocal

set SRC_DIR=src\main\java
set WEBAPP_DIR=src\main\webapp
set BUILD_DIR=build
set CLASSES_DIR=%BUILD_DIR%\classes
set WEBAPP_BUILD_DIR=%BUILD_DIR%\webapp
set LIB_DIR=lib

if not exist "%CLASSES_DIR%" mkdir "%CLASSES_DIR%"
if not exist "%WEBAPP_BUILD_DIR%" mkdir "%WEBAPP_BUILD_DIR%"

echo Copiando recursos web...
xcopy /E /I /Y "%WEBAPP_DIR%\*" "%WEBAPP_BUILD_DIR%\"

echo Compilando clases Java...
javac -d "%CLASSES_DIR%" -cp "%LIB_DIR%/*;C:\xampp\tomcat\lib\servlet-api.jar" "%SRC_DIR%\co\edu\biblioteca\web\modelo\Libro.java" "%SRC_DIR%\co\edu\biblioteca\web\dao\LibroDAO.java" "%SRC_DIR%\co\edu\biblioteca\web\servlet\LibroServlet.java"

if %errorlevel% equ 0 (
    echo.
    echo Compilacion exitosa.
    echo Clases en: %CLASSES_DIR%
    echo Recursos web en: %WEBAPP_BUILD_DIR%
    echo.
    echo Copie el contenido de %BUILD_DIR%\webapp a la carpeta webapps de Tomcat.
) else (
    echo.
    echo ERROR: fallo la compilacion.
    pause
)

endlocal
