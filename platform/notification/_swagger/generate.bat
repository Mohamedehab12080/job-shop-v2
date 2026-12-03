@echo off
setlocal
cd /d "%~dp0"

CALL algoora swagger generate -Mservice-notification --debug
set "code=%errorlevel%"

echo.
if "%code%"=="0" (
    echo Generation completed successfully.
) else (
    echo Generation FAILED ^(exit code %code%^) - see the errors above.
)
echo.
pause
exit /b %code%
