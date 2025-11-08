# Appium Automation Framework

## Project Overview
This project is a Java-based Appium automation framework designed for testing Android applications using an Android emulator. It leverages Cucumber for Behavior-Driven Development (BDD) style testing and Selenium WebDriver for automation. The primary focus is on automating Chrome browser interactions on an Android emulator.

## Requirements and Versions
- Java 21
- Maven (for dependency management and build)
- Appium Server 10.0.0
- Selenium Chrome Driver 4.35.0
- Cucumber 7.15.0
- Android SDK and Emulator configured
- ADB (Android Debug Bridge) installed and accessible in PATH

## Installation Steps
1. Clone the repository:
   ```bash
   git clone <repository-url>
   cd AppiumAutomation
   ```
2. Ensure Java 21 and Maven are installed and configured.
3. Install Appium globally (if not installed):
   ```bash
   npm install -g appium
   ```
4. Start the Appium server manually or let the framework start it automatically.
5. Build the project and download dependencies:
   ```bash
   mvn clean install
   ```
6. Run tests using Maven:
   ```bash
   mvn test
   ```

## File Descriptions

### pom.xml
Maven project file managing dependencies such as Appium Java client, Selenium, Cucumber, and JUnit. It also configures the compiler and test plugins.

### src/test/java/hooks/TestHooks.java
Contains setup and teardown hooks executed before and after test scenarios. It manages:
- Log folder creation
- Starting and stopping ADB log capture
- Starting and stopping the Android emulator
- Starting and stopping the Appium server
- Copying Cucumber reports to the logs folder

### src/test/java/utils/AppiumServerManager.java
Manages the lifecycle of the Appium server:
- Starts the Appium server with specified IP and port from config
- Waits for the server to be ready
- Stops the server and kills existing node processes if any

### src/test/java/utils/ProcessKiller.java
Utility to kill Windows processes by searching command line arguments using PowerShell.

### src/test/java/runner/RunCucumberTest.java
JUnit runner class to execute Cucumber feature files located in `src/test/resources/features`. It specifies glue code packages and report plugins.

### src/test/java/config/ConfigReader.java
Reads configuration properties from `src/test/resources/config.properties` for use throughout the framework.

### src/test/resources/config.properties
Configuration file containing:
- Appium server IP and port
- Emulator name and snapshot
- Chrome URL to be used in tests

### src/test/java/utils/EmulatorManager.java
Manages Android emulator lifecycle:
- Starts emulator with specified AVD and snapshot
- Waits for emulator boot completion
- Checks if emulator is already booted
- Stops emulator (method stub)

### src/test/java/utils/AdbLogManager.java
Manages ADB logcat capture:
- Starts logging to a file in the logs directory
- Stops logging and kills the logcat process

### src/test/java/utils/LogManager.java
Creates timestamped log folders for each test run and provides the log folder path.

### src/test/java/utils/LoggerUtil.java
Wrapper around Java's logging API to log messages to a test.log file inside the current log folder.

### src/test/java/steps/ChromeSteps.java
Step definitions for Cucumber scenarios related to Chrome browser automation on the Android emulator:
- Opens Chrome browser on the emulator
- Verifies Chrome is opened successfully

### src/test/resources/features/chrome.feature
Cucumber feature file defining a scenario to open Google Chrome on the Android emulator and verify it opens.

### logs/
Directory where logs, Appium logs, ADB logs, test logs, and Cucumber reports are stored for each test run with timestamped folders.

## Features of the Automation
- Automated setup and teardown of Android emulator and Appium server
- Captures ADB logs and Appium logs for debugging
- Uses Cucumber for BDD style test scenarios
- Supports running tests on Android emulator with Chrome browser
- Generates HTML and JSON reports for test results
- Logs detailed test execution information

## Future Plans
- Add screenshot capture on test failures for better debugging
- Expand test coverage to include more app scenarios and devices
- Integrate with CI/CD pipelines for automated test execution
- Add support for real devices alongside emulators
- Enhance logging and reporting capabilities

## Running Tests
To run the tests, execute the following Maven command:
```bash
mvn test
```
This will start the emulator, Appium server, run the Cucumber scenarios, and generate reports in the `target/cucumber-reports` directory.

---

This README provides a comprehensive overview of the project structure, setup, and usage to help users and contributors understand and work with the automation framework effectively.
