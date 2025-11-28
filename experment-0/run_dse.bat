@echo off
echo ========================================
echo   DSE Management System
echo   Department of Data Science & Engineering
echo ========================================
echo.
echo Compiling Java files...
if not exist bin mkdir bin

javac -d bin -sourcepath src/main/java src/main/java/com/dsemanagement/*.java src/main/java/com/dsemanagement/model/*.java src/main/java/com/dsemanagement/ui/*.java src/main/java/com/dsemanagement/util/*.java 2>&1

if %ERRORLEVEL% EQU 0 (
    echo.
    echo Compilation successful!
    echo.
    echo Starting DSE Management System...
    echo.
    java -cp bin com.dsemanagement.DSEManagementSystem
) else (
    echo.
    echo Compilation failed! Please check for errors above.
    pause
)

