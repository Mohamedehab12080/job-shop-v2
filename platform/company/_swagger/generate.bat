@echo off
setlocal
set "ROOT_DIR=%~dp0..\..\.."
call "%ROOT_DIR%\scripts\generate-swagger.bat" "%~dp0.." "company-model" "com.jobshop.platform.company" "com/jobshop/platform/company" "company-core"
set "code=%errorlevel%"
echo.
if "%code%"=="0" (
    echo Generation completed successfully.
) else (
    echo Generation FAILED ^(exit code %code%^) - see the errors above.
)
echo.
if not defined CI pause
exit /b %code%
