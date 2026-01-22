# PART 3 — Mobile Automation

## Overview
This project demonstrates a simple mobile automation flow on a sample Android application using Appium, Java, and the Page Object Model (POM).

## Automated Flow
1. Launch the Android application
2. Tap a specific element
3. Verify navigation to the expected page

## Prerequisites
- Java JDK 17 or higher
- Maven
- Appium Server (running)
- Android device or emulator
- Android SDK & ADB configured
- IDE (Eclipse, IntelliJ, or similar)

## Setup & Execution

### 1. Clone the Repository
```bash
git clone <repository-url>
```
```bash
cd mobile-automation-task
```
### 2. Start Appium Server
Ensure the Appium server is running at:

```bash
http://127.0.0.1:4723/wd/hub
```

### 3. Configure Appium Capabilities
The Android APK used for testing is located at:

```bash
src/test/resources/sample-app.apk
```

In HomePageTest.java, the APK path is passed to Appium using desired capabilities so that Appium can automatically install and launch the application.

Configured capabilities include:
- Device name
- Platform name (Android)
- Automation engine (UiAutomator2)
- APK path

### 4. Build and Run the Test
```bash
mvn clean test
```

Appium will install the APK, launch the application, perform the automated steps, and validate the page transition.
