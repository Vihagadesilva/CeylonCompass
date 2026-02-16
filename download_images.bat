@echo off
echo CeylonCompass Image Downloader
echo ==============================
echo.
echo This script will download accurate destination images for your app.
echo.

REM Check if Python is installed
python --version >nul 2>&1
if errorlevel 1 (
    echo Error: Python is not installed or not in PATH.
    echo Please install Python from https://www.python.org/
    pause
    exit /b 1
)

REM Check if requests library is installed
python -c "import requests" >nul 2>&1
if errorlevel 1 (
    echo Installing required library: requests
    pip install requests
    echo.
)

REM Run the download script
echo Running image downloader...
echo.
python download_images.py

echo.
echo Done! Press any key to exit.
pause >nul
