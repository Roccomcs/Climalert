@echo off
REM ---------------------------------------------------------------------------
REM Carga las variables del archivo .env y arranca la aplicacion con el wrapper
REM de Maven (no necesitas tener 'mvn' instalado). Uso:  run.cmd
REM ---------------------------------------------------------------------------
setlocal

REM El proyecto requiere Java 21. Apuntamos JAVA_HOME al JDK 21 instalado para
REM no depender del JDK del PATH (que puede ser una version mas nueva).
if exist "%USERPROFILE%\.jdks\ms-21.0.11\bin\javac.exe" (
  set "JAVA_HOME=%USERPROFILE%\.jdks\ms-21.0.11"
)

if not exist "%~dp0.env" (
  echo [ERROR] No existe el archivo .env. Copia .env.example a .env y completa la API key.
  exit /b 1
)

REM Cargar variables desde .env (ignora comentarios y lineas vacias)
for /f "usebackq eol=# tokens=1,* delims==" %%A in ("%~dp0.env") do (
  if not "%%A"=="" set "%%A=%%B"
)

call "%~dp0mvnw.cmd" spring-boot:run
