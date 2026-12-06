@echo off
setlocal
set "ROOT_DIR=%~dp0..\..\.."
call "%ROOT_DIR%\scripts\generate-swagger.bat" "%~dp0.." "matching-model" "com.jobshop.platform.matching" "com/jobshop/platform/matching" "matching-core"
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
