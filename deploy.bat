@echo off

call mvn clean package
if %ERRORLEVEL% neq 0 (
    echo Build failed!
    pause
    exit /b 1
)

copy /Y "target\SpringMvcHelloWorld.war" "C:\Users\sumi\Downloads\apache-tomcat-10.1.52\webapps\SpringMvcHelloWorld.war"
<<<<<<< HEAD
=======



>>>>>>> 9af6a54 (Week5/6 Assignmney)
