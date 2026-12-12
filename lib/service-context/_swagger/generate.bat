@echo off
setlocal
set "ROOT_DIR=%~dp0..\..\.."
call "%ROOT_DIR%\scripts\generate-swagger.bat" lib-service-context %*
set "code=%errorlevel%"
if not defined CI pause
exit /b %code%
