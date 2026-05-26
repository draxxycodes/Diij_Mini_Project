@echo off
setlocal

rem Mini Project - Automated Demo with Clean Output (Windows)
set "DERBY_HOME=%~dp0.tools\derby\db-derby-10.14.2.0-bin"
set "JAVA_CMD=java"
set "PROJECT_DIR=%~dp0"

cd /d "%PROJECT_DIR%"

echo ========================================
echo Mini Project - Library Loan Management
echo ========================================
echo.
echo Project Overview:
echo   - Library Member Registration
echo   - Book Catalog Management
echo   - Loan Processing with Transactions
echo   - Return Management
echo   - Query Active Loans
echo   - Performance Evaluation
echo.

if not exist "%DERBY_HOME%\lib\derby.jar" (
  echo Derby not found at "%DERBY_HOME%\lib\derby.jar"
  echo Please download Derby or update DERBY_HOME in this script.
  exit /b 1
)

rem Clean previous database
if exist "PriyabrataDB" rmdir /s /q "PriyabrataDB"

echo Initializing system...
echo.

rem Compile sources
javac -d out -sourcepath src src\pkg2341004173\*.java

set "INPUT_FILE=%TEMP%\mini_project_input.txt"
> "%INPUT_FILE%" (
echo 1
echo 2
echo Alice
echo 3
echo 978-0134685991
echo Effective Java
echo 3
echo 978-0201633610
echo Design Patterns
echo 4
echo 1
echo 1
echo 4
echo 2
echo 1
echo 6
echo 1
echo 8
)

"%JAVA_CMD%" -cp "%DERBY_HOME%\lib\*;out" pkg2341004173.MainApp < "%INPUT_FILE%"
del /q "%INPUT_FILE%"

endlocal
