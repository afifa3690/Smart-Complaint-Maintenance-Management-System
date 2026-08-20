@echo off
echo ========================================================
echo     College Complaint Management System Installer
echo ========================================================
echo.

set JAR_URL=https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.41.2.1/sqlite-jdbc-3.41.2.1.jar
set JAR_FILE=sqlite-jdbc.jar

IF NOT EXIST %JAR_FILE% (
    echo [1/3] Downloading SQLite JDBC Driver...
    curl -L %JAR_URL% -o %JAR_FILE%
) ELSE (
    echo [1/3] SQLite JDBC Driver found.
)

echo.
echo [2/3] Compiling Java source code...
mkdir out 2>nul
javac -d out -sourcepath src src\com\ccms\Main.java

IF %ERRORLEVEL% NEQ 0 (
    echo Compilation Failed!
    pause
    exit /b
)

echo.
echo [3/3] Starting Application...
echo.
java -cp "out;%JAR_FILE%" com.ccms.Main

pause
