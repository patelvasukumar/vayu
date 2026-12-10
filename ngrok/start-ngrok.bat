@echo off
cd /d "%~dp0"
ngrok.exe http 8080
pause