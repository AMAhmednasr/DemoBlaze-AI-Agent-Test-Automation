# SauceDemo & Demoblaze Automation Project

A Java-based UI test automation framework for web application testing using Selenium WebDriver, TestNG, Maven, and Allure reporting. The project follows the Page Object Model pattern and includes reusable browser, wait, action, test-data, reporting, and screenshot utilities.

## Overview

This framework supports:

- Selenium WebDriver 4.49.0
- TestNG test execution
- Maven build and dependency management
- Chrome, Edge, Firefox, and Safari browser factories
- Page Object Model architecture
- JSON and properties-based test data
- Allure reporting
- Screenshot capture through the TestNG listener
- Explicit waits through `WaitBot`
- Reusable browser interactions through `ActionsBots`
- Selenium Manager for browser driver management

The current automated tests cover login and cart behavior for SauceDemo. In addition, the project includes manual QA documentation for the Demoblaze shopping-cart workflow.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Selenium Java 4.49.0 | Browser automation |
| TestNG 7.12.0 | Test framework and lifecycle management |
| Maven | Build and dependency management |
| Allure TestNG | Test reports and execution evidence |
| Log4j 2 | Logging |
| JSON Simple | JSON test data |
| Apache POI | Excel data support |

## Project Structure

```text
POM/
├── .github/
│   └── copilot-instructions.md
├── Allure_Commands/
├── Reports/
├── docs/
│   └── shopping-cart/
│       ├── shopping-cart-test-scenarios.md
│       ├── shopping-cart-detailed-test-cases.md
│       └── shopping-cart-test-coverage-matrix.md
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── Allure_Commands/
│   │   │   ├── bots/
│   │   │   │   ├── ActionsBots.java
│   │   │   │   └── WaitBot.java
│   │   │   ├── CustomListners/
│   │   │   │   └── TestNGListner.java
│   │   │   ├── drivers/
│   │   │   │   ├── Browser.java
│   │   │   │   ├── WebDriverFactory.java
│   │   │   │   ├── ChromeFactory.java
│   │   │   │   ├── EdgeFactory.java
│   │   │   │   ├── FirefoxFactory.java
│   │   │   │   └── SafariFactory.java
│   │   │   ├── Pages/
│   │   │   │   ├── LoginPage.java
│   │   │   │   └── HomePage.java
│   │   │   └── utils/
│   │   │       ├── AllureUtils.java
│   │   │       ├── ExcelReader.java
│   │   │       ├── JsonReader.java
│   │   │       ├── PropertyReader.java
│   │   │       └── ScreenShotsUtils.java
│   │   └── resources/
│   │       ├── allure.properties
│   │       └── data.properties
│   └── test/
│       └── java/
│           ├── TestData/
│           │   ├── login-data.json
│           │   ├── LoginTestData.java
│           │   └── LoginTestDataReader.java
│           └── Tests/
│               ├── HomeTest.java
│               └── WebPortal/Login/LoginTest.java
├── target/
├── test-output/
├── pom.xml
└── README.md
```

## Architecture

### Page Object Model

Page classes encapsulate locators and page interactions:

- `LoginPage` — login fields, login action, and login validation.
- `HomePage` — inventory/cart action and cart badge validation.

### Browser Management

`WebDriverFactory` creates and stores the active WebDriver for the current test thread. `Browser` delegates browser setup to the Chrome, Edge, Firefox, or Safari factory implementation.

A fresh browser session is created in `@BeforeMethod`, and `quit()` is called in `@AfterMethod`.

### Reusable Utilities

- `ActionsBots` provides click, type, text, scrolling, and alert operations.
- `WaitBot` provides explicit visibility, clickability, presence, text, URL, and custom waits.
- `JsonReader` and `LoginTestDataReader` load structured test data.
- `PropertyReader` loads framework properties.
- `ScreenShotsUtils` captures execution screenshots.
- `AllureUtils` manages Allure results and environment information.

### TestNG Lifecycle

`TestNGListner`:

- Logs test and method lifecycle events.
- Captures screenshots after invoked test methods.
- Cleans and initializes Allure results.
- Writes Allure environment information after execution.

## Prerequisites

Before running the project, install:

1. Java 21 or a compatible JDK.
2. Apache Maven.
3. Google Chrome, Microsoft Edge, Firefox, or Safari as required.
4. Allure Commandline, if generating an Allure HTML report locally.

Confirm the tools are available:

```powershell
java -version
mvn -version
allure --version
```

## Setup

Clone or open the project, then download dependencies:

```powershell
mvn clean compile
```

Or build and download test dependencies:

```powershell
mvn clean test-compile
```

## Test Data

Login test data is stored in:

```text
src/test/java/TestData/login-data.json
```

Framework properties are stored in:

```text
src/main/resources/data.properties
src/main/resources/allure.properties
```

Do not store real passwords, tokens, or sensitive information in source-controlled test data.

## Running Tests

Run the complete Maven test suite:

```powershell
mvn clean test
```

Run a specific TestNG class:

```powershell
mvn test -Dtest=Tests.WebPortal.Login.LoginTest
```

Run the home/cart test:

```powershell
mvn test -Dtest=Tests.HomeTest
```

The browser defaults to Chrome in the existing test setup. Browser support is implemented for Chrome, Edge, Firefox, and Safari through the browser factory classes.

## Allure Reports

Test execution writes Allure results according to:

```text
src/main/resources/allure.properties
```

The current result directory is:

```text
test-output/allure-results
```

Generate and open an Allure report:

```powershell
allure generate test-output/allure-results --clean -o Reports/allure-report
allure open Reports/allure-report
```

Generated reports and test artifacts are stored outside source code and should not be manually edited.

## Screenshots

Screenshots are captured by `TestNGListner` after test methods. Keep screenshots in the framework's configured screenshot location and use test names as descriptive identifiers.

## Shopping Cart QA Documentation

Manual test documentation for the Demoblaze Add Product to Shopping Cart workflow is available in:

```text
docs/shopping-cart/
```

- `shopping-cart-test-scenarios.md` — scenario inventory and objectives.
- `shopping-cart-detailed-test-cases.md` — execution-ready manual test cases.
- `shopping-cart-test-coverage-matrix.md` — traceability and coverage information.

These documents contain behavior observed during Selenium browser exploration and clearly identify application behavior that still requires clarification.

## Generated Directories

The following directories contain generated or historical output:

- `target/` — Maven build output.
- `test-output/` — TestNG and Allure execution output.
- `Reports/` — Generated reports.

Do not manually edit generated class or report files.

## Coding and Contribution Guidelines

- Follow the existing Page Object Model structure.
- Use `WaitBot` for explicit waits.
- Use `ActionsBots` for reusable browser interactions.
- Reuse `WebDriverFactory` for browser lifecycle management.
- Do not use `Thread.sleep()` or implicit waits.
- Use browser-specific Selenium Options classes.
- Keep credentials and sensitive values outside source control.
- Keep test data separate from test logic.
- Use meaningful TestNG names and Allure annotations.
- Create a fresh browser session per test.
- Always terminate WebDriver sessions with `quit()`.

## Troubleshooting

### Browser does not start

- Confirm the browser is installed.
- Confirm Selenium Manager can access the browser and network.
- Verify the selected browser name is one of `chrome`, `edge`, `firefox`, or `safari`.

### Maven cannot compile

- Verify Java 21 is configured in `JAVA_HOME`.
- Run `mvn clean test-compile` to refresh dependencies and compilation.

### Allure report cannot be generated

- Confirm Allure Commandline is installed.
- Confirm `test-output/allure-results` contains generated result files.

### Element synchronization fails

- Use `WaitBot` instead of increasing arbitrary timeout values.
- Verify that the wait condition matches the actual next browser action.
