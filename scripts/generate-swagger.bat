@echo off
setlocal
REM Shared OpenAPI / Swagger codegen helper driven directly by Maven profiles.
REM Usage: generate-swagger.bat <module-dir> <model-artifact-dir> <package-prefix> <package-relpath> [core-artifact-dir]

set "MOD_DIR=%~1"
set "MODEL_DIR=%~2"
set "PKG_PREFIX=%~3"
set "PKG_REL=%~4"
set "CORE_DIR=%~5"

echo === Generating Swagger models for %PKG_PREFIX% ===
call mvn -f "%MOD_DIR%\%MODEL_DIR%\pom.xml" process-sources -Pservice-swagger-models "-Dswagger.package.path.prefix=%PKG_PREFIX%"
if errorlevel 1 exit /b 1

set "GEN_MODEL_OUT=%MOD_DIR%\%MODEL_DIR%\src\main\java\%PKG_REL%\model\generated"

if exist "%GEN_MODEL_OUT%\ErrorVTO.java" del /q "%GEN_MODEL_OUT%\ErrorVTO.java"
if exist "%GEN_MODEL_OUT%\AppLanguages.java" del /q "%GEN_MODEL_OUT%\AppLanguages.java"

if /I not "%MODEL_DIR%"=="common-model" (
    for %%F in (TitleTO.java DescriptionTO.java NewRecordVTO.java LookupVTO.java LightLookupVTO.java LookupDTO.java LookupResultSet.java RecordAttributeVTO.java) do (
        if exist "%GEN_MODEL_OUT%\%%F" del /q "%GEN_MODEL_OUT%\%%F"
    )
)
if /I not "%MODEL_DIR%"=="user-adapter-model" (
    for %%F in (CreationVTO.java ModificationVTO.java LightUserVTO.java LightUserResultSet.java Genders.java) do (
        if exist "%GEN_MODEL_OUT%\%%F" del /q "%GEN_MODEL_OUT%\%%F"
    )
)
if /I not "%MODEL_DIR%"=="sql-db-adapter-model" (
    if exist "%GEN_MODEL_OUT%\OrderDirections.java" del /q "%GEN_MODEL_OUT%\OrderDirections.java"
)
if /I not "%MODEL_DIR%"=="notification-model" (
    if exist "%GEN_MODEL_OUT%\NotificationType.java" del /q "%GEN_MODEL_OUT%\NotificationType.java"
)

if not "%CORE_DIR%"=="" (
    echo === Generating Swagger controllers for %PKG_PREFIX% ===
    call mvn -f "%MOD_DIR%\%CORE_DIR%\pom.xml" process-sources -Pservice-swagger-controllers "-Dswagger.package.path.prefix=%PKG_PREFIX%"
    if errorlevel 1 exit /b 1
)

exit /b 0
