@echo off
rem Ejecuta SalinaTrazable. Usa este archivo si el puerto 8080 esta ocupado
rem por otro proyecto: aqui la aplicacion arranca en el puerto 8090.
cd /d "%~dp0"
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8090
pause
