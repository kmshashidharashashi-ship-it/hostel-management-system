@echo off
title Hostel Management System - Zero Config Standalone Mode (H2)
echo ====================================================================
echo Starting Hostel Management System in Standalone Mode (No MySQL needed)...
echo ====================================================================
echo.

where mvn >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo [ERROR] Maven (mvn) command was not found in your system PATH!
    pause
    exit /b 1
)

echo [INFO] Starting Spring Boot with in-memory database on http://localhost:8080/
echo [INFO] Ready in a few seconds...
echo.

mvn spring-boot:run -Dspring-boot.run.profiles=h2
pause
