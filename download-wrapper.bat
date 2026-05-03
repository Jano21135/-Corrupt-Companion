@echo off
echo Downloading Gradle wrapper...
curl -L -o gradle\wrapper\gradle-wrapper.jar "https://raw.githubusercontent.com/gradle/gradle/v8.5.0/gradle/wrapper/gradle-wrapper.jar"
if exist gradle\wrapper\gradle-wrapper.jar (
    echo Download successful!
) else (
    echo Download failed. Please download manually from:
    echo https://github.com/gradle/gradle/releases/download/v8.5.0/gradle-8.5-wrapper.jar
    echo And place it in: gradle\wrapper\gradle-wrapper.jar
)
pause
