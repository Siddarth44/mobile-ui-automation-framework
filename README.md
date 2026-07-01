# Mobile UI Automation Framework

## Overview

This project is a mobile UI automation framework developed using Java, Appium, TestNG, and Cucumber, following the Page Object Model (POM) design pattern.

The primary goal was to build a framework that is clean, maintainable, and easy to extend. The framework has been validated on Android using the Sauce Labs Sample App and has been structured to support iOS with a separate driver implementation and platform-specific locators.

### What I Chose and Why

#### Language

I chose Java because it is widely used for automation, has strong community support, and integrates well with Appium, Selenium, TestNG, and Cucumber.

#### Appium

Appium was selected because it allows automation of both Android and iOS applications using a single framework. This makes it easier to maintain one codebase while supporting multiple platforms.

#### TestNG

TestNG was used for assertions and test execution because it provides a flexible test lifecycle, good reporting support, and can be extended for parallel execution in the future.

#### Cucumber

Cucumber was chosen to implement the test scenarios in BDD format. This makes the scenarios easy to read and understand for both technical and non-technical stakeholders.

#### Page Object Model

The framework follows the Page Object Model (POM) design pattern. Keeping locators and page actions separate from test logic improves readability, reduces code duplication, and makes maintenance easier when the application changes.

### Prerequisites

Before running the project, ensure the following software is installed:

Java 17
Maven 3.9+
Node.js
Appium Server (2.x)
Android Studio
Android SDK
Android Emulator or Physical Android Device

For iOS execution:

macOS
Xcode
Appium XCUITest Driver
iOS Simulator

### Project Setup

Clone or extract the project.
Place the application APK under:
apps/sample.apk
Install project dependencies:
mvn clean install
Start the Appium server:
appium
Start an Android emulator or connect a physical Android device.

### Running Mobile Tests

#### Android

Tests can be executed either from IntelliJ by running TestRunner.java or using Maven:

mvn clean test -Dplatform=android

#### iOS

The framework includes an IOSDriverManager and iOS-ready page objects.

mvn clean test -Dplatform=ios

Note: Although the framework has been designed to support iOS, execution was not validated during this assessment because a macOS/Xcode environment was not available.

### Running API Tests

API automation was not implemented as part of this assessment.

However, the project has been structured so API tests can be added later (for example using Rest Assured) without changing the overall framework design.

### Configuration Approach

The framework uses external configuration files located under:

src/test/resources/config/

Separate configuration files are maintained for Android and iOS.

Examples of configurable values include:

Platform Name
Device Name
Platform Version
Appium Server URL
Application Path
App Package
App Activity
Reset Behaviour

The target platform can be selected during execution:

-Dplatform=android

or

-Dplatform=ios

This approach avoids hardcoding values and makes switching environments straightforward.

### Framework Structure

The framework has been organised into separate layers to keep responsibilities clear.

#### Driver Layer

Responsible for creating and managing Appium driver instances.

DriverFactory
DriverManager
AndroidDriverManager
IOSDriverManager

#### Page Layer

Implements the Page Object Model.

LoginPage
ProductsPage
CartPage
MenuPage

Each page contains its own locators and business actions.

#### Utility Layer

Common reusable operations are placed in the CommonActions class, including:

Click
Enter Text
Explicit Waits
Scroll
Screenshot Capture

#### Hooks

Cucumber Hooks manage:

Driver initialization
Driver cleanup
Screenshot capture for failed scenarios

### Key Design Decisions

Some of the important design decisions made while building the framework include:

Using the Page Object Model to separate page interactions from test logic.
Implementing a Driver Factory to support multiple platforms.
Using ThreadLocal Driver Management to make the framework ready for future parallel execution.
Externalising configuration using property files instead of hardcoded values.
Creating a reusable CommonActions class to minimise duplicate code.
Using Cucumber for readable and maintainable BDD scenarios.

These decisions make the framework easier to maintain and extend.

### Test Scenarios Implemented

The following scenarios have been automated:

Successful Login
Invalid Login
Add Product to Cart
Successful Logout

Each scenario starts with a new Appium session, ensuring that tests remain independent and do not affect one another.

### Logging

The framework uses Log4j2 for execution logging.

Execution logs are written to:

logs/framework.log

The logs capture important events such as:

Driver initialization
Platform selection
Application launch
Login
Cart actions
Logout
Scenario failures
Driver shutdown

### Reporting

The framework generates:

Cucumber HTML Report
Cucumber JSON Report

For failed scenarios:

A screenshot is automatically captured.
The screenshot is saved under the screenshots folder.
The screenshot is also attached to the Cucumber scenario.

### How AI Was Used During the Assessment

AI (ChatGPT) was used as a development assistant throughout this assessment.

It was mainly used to:

Discuss framework architecture and project structure.
Compare different implementation approaches.
Research Appium best practices.
Troubleshoot Appium, Maven, and dependency compatibility issues.
Review code structure and suggest improvements.
Help prepare documentation and the README.

All implementation, debugging, integration, execution, and validation were completed manually after reviewing the suggestions.

### Handling Challenges and Trade-offs

During development, I encountered a few practical challenges.

The most significant issue was resolving Appium and Selenium dependency compatibility, which initially prevented the framework from executing successfully. This was resolved by reviewing Maven dependencies, rebuilding the project, and validating the runtime environment.

Another challenge was handling synchronization for certain UI elements. Explicit waits were introduced where appropriate to improve reliability and reduce flaky behaviour.

The framework currently supports Android execution. Although the architecture supports iOS, execution could not be validated due to the lack of a macOS/Xcode environment. The design was intentionally kept platform-independent so iOS support can be added with minimal changes.

Where possible, I preferred reusable components over quick fixes to keep the framework maintainable.

### Future Improvements

Given additional time, the framework could be enhanced by adding:

API automation using Rest Assured
Parallel execution
CI/CD integration (GitHub Actions/Jenkins)
Cloud execution using BrowserStack or Sauce Labs
Enhanced reporting with Extent Reports
Data-driven testing
Environment-specific execution profiles

### Notes

This framework was developed solely for the purpose of this assessment and does not contain any proprietary or confidential code from any current or previous employer.

