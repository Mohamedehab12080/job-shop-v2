@echo off
setlocal
set "ROOT_DIR=%~dp0..\..\.."
call "%ROOT_DIR%\scripts\generate-swagger.bat" service-notification %*
set "code=%errorlevel%"
if not defined CI pause
exit /b %code%
