@echo off
echo ====================================
echo Compiling Calculator Project...
echo ====================================

if exist bin (
    rmdir /s /q bin
)

mkdir bin

javac -encoding UTF-8 -d bin -sourcepath src\main\java src\main\java\com\calculator\common\*.java src\main\java\com\calculator\server\*.java src\main\java\com\calculator\client\*.java

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ====================================
    echo Compilation successful!
    echo ====================================
) else (
    echo.
    echo ====================================
    echo Compilation failed!
    echo ====================================
)

pause
