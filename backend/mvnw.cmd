@echo off
setlocal
set BASE_DIR=%~dp0
set MAVEN_VERSION=3.9.9
set MAVEN_BIN=%BASE_DIR%\.mvn\wrapper\apache-maven-%MAVEN_VERSION%\bin\mvn.cmd

if not exist "%MAVEN_BIN%" (
  echo Baixe o Maven %MAVEN_VERSION% em .mvn\wrapper antes de executar no Windows.
  exit /b 1
)

"%MAVEN_BIN%" %*
