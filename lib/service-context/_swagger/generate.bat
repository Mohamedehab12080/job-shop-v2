@echo off
REM Windows equivalent of generate.sh. Keeps the window open after the run - on
REM success AND on error - so the output (and any error) stays visible.
setlocal
cd /d "%~dp0"

call algoora swagger generate -Mlib-service-context --debug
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
