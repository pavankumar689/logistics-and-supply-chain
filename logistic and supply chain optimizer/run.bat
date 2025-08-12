@echo off
echo Compiling Logistics Application...

REM Create bin directory if it doesn't exist
if not exist "bin" mkdir bin

REM Compile the main application file
javac -d bin -cp "src/main/java" LogisticsApp.java

if %ERRORLEVEL% EQU 0 (
    echo Compilation successful!
    echo Starting Logistics Application...
    java -cp "bin;src/main/java" LogisticsApp
) else (
    echo Compilation failed!
    pause
) 