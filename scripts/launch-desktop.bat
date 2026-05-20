@echo off
setlocal
set "APP=%~dp0..\composeApp\build\compose\binaries\main\app\BGitHub-Store\BGitHub-Store.exe"
if not exist "%APP%" (
    set "LEGACY=%~dp0..\composeApp\build\compose\binaries\main\app\GitHub-Store\GitHub-Store.exe"
    if exist "%LEGACY%" set "APP=%LEGACY%"
)
if not exist "%APP%" (
    echo Portable build not found. Run from repo root:
    echo   gradlew :composeApp:createDistributable
    echo.
    echo Or install from:
    echo   composeApp\build\compose\binaries\main\exe\BGitHub-Store-*.exe
    pause
    exit /b 1
)
start "" "%APP%"
