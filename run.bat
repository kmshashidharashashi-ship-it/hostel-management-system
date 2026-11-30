@echo off
title Hostel Management System - Spring Boot Runner
echo ====================================================================
echo Starting Hostel Management System...
echo ====================================================================
echo.

:: Check if Maven is available
where mvn >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo [ERROR] Maven (mvn) command was not found in your system PATH!
    echo Please run the project using Eclipse or VS Code with Java Extension Pack.
    pause
    exit /b 1
)

echo [INFO] Starting Spring Boot Backend on http://localhost:8080/
echo [INFO] Press Ctrl+C at any time to stop the server.
echo.

:: Launch the application
mvn spring-boot:run
pause
