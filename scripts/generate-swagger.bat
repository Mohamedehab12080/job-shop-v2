@echo off
setlocal
REM Config-driven OpenAPI / Swagger codegen launcher (see scripts\swagger-modules.json).
REM Examples:
REM   scripts\generate-swagger.bat service-user
REM   scripts\generate-swagger.bat --all -o
REM   scripts\generate-swagger.bat --list

where python >nul 2>nul
if %errorlevel%==0 (
    python "%~dp0swagger_codegen.py" %*
    exit /b %errorlevel%
)

py -3 "%~dp0swagger_codegen.py" %*
exit /b %errorlevel%
