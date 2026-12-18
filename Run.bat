@echo off
cd /d "%~dp0"
if defined JAVA_HOME set "PATH=%JAVA_HOME%\bin;%PATH%"
for /d %%D in ("%USERPROFILE%\.jdks\*") do if exist "%%D\bin\javac.exe" set "PATH=%%D\bin;%PATH%"
if not exist build mkdir build
javac -d build *.java
if errorlevel 1 goto end
java -cp build Main
:end
pause
