@REM Maven Wrapper startup batch script
@echo off
setlocal
set MAVEN_PROJECTBASEDIR=%~dp0
if "%JAVA_HOME%"=="" (
  echo JAVA_HOME no esta definido. 1>&2
  exit /b 1
)
"%JAVA_HOME%\bin\java.exe" -Dmaven.multiModuleProjectDirectory=%MAVEN_PROJECTBASEDIR% -classpath %MAVEN_PROJECTBASEDIR%.mvn\wrapper\maven-wrapper.jar org.apache.maven.wrapper.MavenWrapperMain %*
set MAVEN_EXIT_CODE=%ERRORLEVEL%
endlocal & exit /b %MAVEN_EXIT_CODE%
