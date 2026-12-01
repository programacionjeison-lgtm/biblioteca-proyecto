@echo off
:: Script de despliegue en Apache Tomcat (Windows)
:: Edita la variable TOMCAT_WEBAPPS con la ruta de tu Tomcat

setlocal

set BUILD_DIR=build\webapp
set TOMCAT_WEBAPPS=C:\Tomcat10\webapps\biblioteca-web

if not exist "%TOMCAT_WEBAPPS%" (
    echo Creando directorio de despliegue...
    mkdir "%TOMCAT_WEBAPPS%"
)

echo Copiando archivos a Tomcat...
xcopy /E /I /Y "%BUILD_DIR%\*" "%TOMCAT_WEBAPPS%\"

echo.
echo Despliegue completado en: %TOMCAT_WEBAPPS%
echo Reinicie Tomcat y acceda a: http://localhost:8080/biblioteca-web/
echo.
pause

endlocal
