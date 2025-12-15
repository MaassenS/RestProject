@echo off
SETLOCAL

:: =================================================================
:: SCRIPT DE DEPLOY AUTOMATICO PARA WINDOWS
:: =================================================================
:: Este script compila, implanta e inicia o RestWebServer.
:: O banco de dados e a tabela sao criados automaticamente.
::
:: UNICO PONTO DE ATENCAO:
:: A variavel JAVA_HOME abaixo deve apontar para uma instalacao
:: valida do JDK (versao 8 ou superior).
:: =================================================================

:: --- CONFIGURACAO ---
SET "JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-17.0.17.10-hotspot"
SET "TOMCAT_HOME=%~dp0Tomcat\apache-tomcat-9.0.113-windows-x64\apache-tomcat-9.0.113"
SET "PROJECT_HOME=%~dp0RestWebServer"
SET "CATALINA_HOME=%TOMCAT_HOME%"

echo.
echo ### INICIANDO DEPLOY AUTOMATICO ###
echo.

:: --- FASE 1: PREPARACAO ---

echo [1/5] Parando o Tomcat (se estiver rodando)...
call "%TOMCAT_HOME%\bin\shutdown.bat" >nul 2>&1

echo [2/5] Limpando arquivos antigos do Tomcat...
if exist "%TOMCAT_HOME%\webapps\RestWebServer.war" (
    del /F /Q "%TOMCAT_HOME%\webapps\RestWebServer.war"
)
if exist "%TOMCAT_HOME%\webapps\RestWebServer" (
    rmdir /S /Q "%TOMCAT_HOME%\webapps\RestWebServer"
)

:: --- FASE 2: BUILD ---

echo [3/5] Compilando o projeto com Maven...
cd /d "%PROJECT_HOME%"
call mvn clean package >nul

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ERRO: A compilacao do Maven falhou. Abortando.
    pause
    exit /b 1
)

:: --- FASE 3: DEPLOY ---

echo [4/5] Copiando o novo .war para o Tomcat...
copy /Y "%PROJECT_HOME%\target\RestWebServer.war" "%TOMCAT_HOME%\webapps\" >nul

:: --- FASE 4: INICIAR E FINALIZAR ---

echo [5/5] Iniciando o Tomcat...
start "Tomcat Server" "%TOMCAT_HOME%\bin\startup.bat"

echo.
echo Aguardando 15 segundos para o servidor iniciar...
ping 127.0.0.1 -n 15 > nul

echo Abrindo a aplicacao no navegador...
start "" "http://localhost:8080/RestWebServer/"

echo.
echo ### PROCESSO CONCLUIDO! ###
echo.
pause
ENDLOCAL
