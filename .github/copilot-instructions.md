# GitHub Copilot Instructions

## 1. Project Overview

This project is a Java-based UI Test Automation Framework built using:

- Java
- Selenium WebDriver 4.49.0
- TestNG
- Maven
- Allure Reports
- JSON and Excel test data
- Page Object Model (POM)

The framework supports multiple browsers, reusable utilities, explicit waits, screenshots, and automated test execution.

### General Rules

- Always inspect the existing implementation before making changes.
- Follow the current project architecture.
- Reuse existing classes, methods, and utilities.
- Do not create duplicate functionality.
- Do not introduce unnecessary dependencies.
- Do not modify unrelated files.
- Prioritize maintainability, reliability, readability, and reusability.

## 2. Project Architecture

Follow the existing project structure:

- Allure_Commands: Allure reporting commands and configuration guidance.
- bots: Reusable browser interaction and waiting utilities.
- CustomListners: TestNG listeners and execution event handling.
- drivers: Browser configuration, driver factories, and WebDriver management.
- Pages: Page Object Model classes.
- utils: Shared utilities for reporting, screenshots, JSON, Excel, and properties.
- resources: Framework configuration and environment properties.
- TestData: External test data.
- Tests: TestNG automated test cases.
- Reports: Generated Allure reports.
- test-output: Test execution results and generated artifacts.

Do not rename existing packages, classes, or methods without a valid reason.

Keep the existing architecture consistent when adding new functionality.

## 3. Selenium Browser Automation

This project uses Selenium 4.49.0.

### Official Documentation

- Documentation index: https://www.selenium.dev/llms.txt
- Selenium documentation: https://www.selenium.dev/documentation/
- Selenium examples: https://github.com/SeleniumHQ/seleniumhq.github.io/tree/trunk/examples

Rules:

- Use Selenium 4.49.0 APIs only.
- Never use Selenium 3 or earlier APIs.
- Do not use deprecated APIs.
- Fetch the relevant official documentation before using an API you are uncertain about.
- Do not use legacy Selenium documentation as a basis for new code.
- Do not use Chrome DevTools Protocol (CDP).
- Use WebDriver BiDi for supported browser events, console logs, JavaScript errors, and network interception.
- Never invent methods or assume an API exists.
- Don't use @dataProvider unless I request this approuch for specific tests

## 4. Browser and Driver Management

Use the existing Browser and WebDriverFactory architecture.

Rules:

- Use browser-specific Options classes.
- Use ChromeOptions, EdgeOptions, and FirefoxOptions.
- Never use DesiredCapabilities.
- Never pass raw capability maps.
- Use Selenium Manager for driver management.
- Do not add WebDriverManager dependencies.
- Do not manually download browser drivers.
- Do not configure executable paths for browser drivers.
- Use the appropriate headless browser argument when required.
- Keep browser configuration centralized in the existing driver architecture.
- Preserve support for Chrome, Edge, Firefox, and Safari where applicable.

## 5. WebDriver Lifecycle

- Create one fresh browser session per test.
- Never share a WebDriver instance between tests.
- Never store WebDriver in a global variable.
- Do not introduce static shared drivers.
- Always terminate sessions using quit, not close.
- Use the appropriate TestNG setup and teardown lifecycle.
- Ensure driver cleanup happens even when tests fail.
- Follow the existing driver factory and lifecycle implementation.

## 6. Page Object Model (POM)

Follow the Page Object Model design pattern.

### Page Classes

- Each page class should represent a specific application page or reusable component.
- Keep locators separate from interaction logic.
- Encapsulate page interactions inside page classes.
- Create reusable methods for common operations.
- Keep page classes focused on their responsibilities.
- Avoid duplicated interaction methods.
- Avoid mixing test scenarios with page implementation.
- Keep assertions primarily in test classes unless an existing project convention requires otherwise.

### Locators

Follow this locator priority:

1. ID.
2. Name.
3. CSS selectors using stable attributes.
4. XPath only when necessary.

Additional rules:

- Prefer stable attributes such as data-test.
- Never use absolute XPath.
- Avoid generated class names.
- Avoid fragile locators based on element positions.
- Avoid unnecessary complex XPath expressions.
- Declare locators separately from the code that finds elements.
- Prioritize locator readability and maintainability.

## 7. Waiting Strategy

Use the existing WaitBot utility.

Rules:

- Never use Thread.sleep().
- Never use implicit waits.
- Use explicit waits.
- Wait for the actual condition required by the next operation.
- Use visibility, clickability, presence, and other appropriate conditions.
- Avoid unnecessary waiting.
- Do not increase timeout values just to hide flaky tests.
- Investigate the actual synchronization issue before modifying timeout values.
- Do not create another wait utility when the existing WaitBot already supports the required functionality.

## 8. Browser Actions and Interactions

Use the existing ActionsBots utility for reusable browser interactions.

It should be responsible for common operations such as:

- Clicking elements.
- Entering text.
- Clearing input fields.
- Scrolling.
- Hovering.
- Keyboard interactions.
- Dropdown interactions.

Rules:

- Reuse existing interaction methods.
- Avoid duplicated browser interaction logic.
- Do not use JavaScript clicks as the default solution.
- Use JavaScript only when technically justified.
- Handle stale elements through proper synchronization and element lookup.
- Keep interaction utilities reusable and maintainable.

## 9. TestNG Standards

Use TestNG as the primary test execution framework.

Rules:

- Use appropriate TestNG annotations.
- Follow the correct test lifecycle.
- Keep tests independent.
- Avoid unnecessary dependencies between test methods.
- Use DataProviders for data-driven testing.
- Use meaningful test names.
- Keep test methods focused on individual scenarios.
- Use appropriate assertions.
- Include positive and negative test scenarios.
- Cover boundary conditions and validation scenarios.
- Avoid hardcoded test data.
- Avoid duplicated test logic.

### Test Design

Test cases should be:

- Independent.
- Repeatable.
- Readable.
- Maintainable.
- Reliable.
- Focused on verifying expected application behavior.

## 10. Test Data Management

Reuse the existing utilities:

- JsonReader.
- ExcelReader.
- PropertyReader.

Rules:

- Keep test data separate from test logic.
- Use JSON for structured test data when appropriate.
- Use Excel when spreadsheet-driven testing is required.
- Use properties files for framework and environment configuration.
- Avoid hardcoded credentials.
- Never commit passwords, tokens, or sensitive information.
- Keep test data reusable.
- Avoid duplicating test data across multiple files unnecessarily.

## 11. Allure Reporting

Maintain the existing Allure reporting integration.

Relevant components:

- AllureUtils.
- TestNGListner.
- Allure configuration.
- Allure Commands.

Rules:

- Preserve existing Allure configuration.
- Use meaningful test descriptions.
- Organize tests using appropriate Allure annotations.
- Use appropriate severity levels.
- Attach screenshots when useful.
- Attach relevant execution evidence.
- Capture screenshots for failed tests through the existing listener.
- Avoid duplicating reporting functionality.
- Do not manually modify generated Allure report files.
- Preserve report history when required by the existing workflow.

## 12. Screenshot Management

Use the existing ScreenShotsUtils utility.

Rules:

- Keep screenshots in the existing screenshot directory.
- Use descriptive screenshot names.
- Capture screenshots at appropriate execution points.
- Avoid duplicated screenshot implementations.
- Preserve existing listener integration.
- Do not store generated screenshots inside source-code directories.

## 13. Logging and Exception Handling

Follow the existing framework logging approach.

Rules:

- Use meaningful log messages.
- Log important test execution steps.
- Log useful debugging information.
- Never silently ignore exceptions.
- Avoid empty catch blocks.
- Do not use exceptions as normal control flow.
- Handle exceptions appropriately.
- Preserve the original exception when rethrowing.
- Never log passwords, tokens, or sensitive information.

## 14. Code Quality and SOLID Principles

Follow clean code and software engineering best practices.

Apply:

- Single Responsibility Principle.
- Open/Closed Principle.
- Liskov Substitution Principle.
- Interface Segregation Principle.
- Dependency Inversion Principle.
- DRY: Don't Repeat Yourself.
- KISS: Keep It Simple.

Additional rules:

- Use meaningful class and method names.
- Keep methods focused.
- Avoid duplicated code.
- Avoid unnecessary abstractions.
- Avoid oversized classes.
- Keep responsibilities separated.
- Prefer reusable components.
- Maintain consistent coding conventions.
- Do not introduce design patterns without a real need.

## 15. Maven and Dependencies

Use Maven for dependency and build management.

Rules:

- Always inspect pom.xml before adding dependencies.
- Reuse existing dependencies whenever possible.
- Do not introduce duplicate dependencies.
- Do not arbitrarily upgrade dependency versions.
- Preserve existing Maven plugins and configurations.
- Maintain compatibility with the configured Java version.
- Avoid unnecessary dependency changes.
- Verify the project builds after significant modifications.

## 16. Generated Files and Directories

The following directories contain generated files:

- target/
- test-output/
- Reports/

Rules:

- Do not manually edit generated class files.
- Do not manually modify generated Allure reports