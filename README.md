# DemoBlaze AI Agent Test Automation

A Java-based test automation project focused on e-commerce workflows using Selenium WebDriver, TestNG, and Maven. The project also uses GitHub Copilot AI Agent and Selenium MCP to support application exploration, test design, and automation implementation.

## Overview

The project demonstrates an AI-assisted QA workflow, from exploring the application to implementing automated tests.

**Main workflow:**
- User Login
- Add Product to Shopping Cart
- Verify Shopping Cart

## Technologies

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Selenium WebDriver | Browser automation |
| TestNG | Test execution |
| Maven | Build and dependency management |
| Allure | Test reporting |
| GitHub Copilot AI Agent | AI-assisted test analysis and implementation |
| Selenium MCP | Browser-based application exploration |

## Key Features

- End-to-end UI test automation.
- Page Object Model (POM).
- Reusable browser and wait utilities.
- Test data management.
- Screenshots and test execution reports.
- AI-assisted application exploration and test implementation.
- Detailed test scenarios and test cases.

## Project Structure

```text
DemoBlaze-AI-Agent-Test-Automation/
├── .github/
│   └── copilot-instructions.md
├── docs/
│   └── shopping-cart/
│       ├── shopping-cart-test-scenarios.md
│       ├── shopping-cart-detailed-test-cases.md
│       └── shopping-cart-test-coverage-matrix.md
├── src/
│   ├── main/
│   │   ├── java/
│   │   └── resources/
│   └── test/
│       ├── java/
│       └── resources/
├── Reports/
├── test-output/
├── pom.xml
└── README.md
```

## AI-Assisted Testing Approach

**Selenium MCP**
- Explore the application through browser interactions.
- Understand the actual user journey.
- Identify application behavior and validations.

**GitHub Copilot AI Agent**
- Inspect the existing automation framework.
- Analyze project structure and instructions.
- Assist with test documentation and automation implementation.
- Reuse existing framework components.

## Test Documentation

The `docs/shopping-cart/` directory contains:

1. `shopping-cart-test-scenarios.md` – Test scenarios and objectives.
2. `shopping-cart-detailed-test-cases.md` – Detailed test steps and expected results.
3. `shopping-cart-test-coverage-matrix.md` – Test coverage and traceability.

## Prerequisites

- Java 21 or compatible JDK.
- Apache Maven.
- Google Chrome or another supported browser.
- Allure Commandline (for local HTML reports).

Verify installation:

```bash
java -version
mvn -version
allure --version
```

## Setup

Clone the repository:

```bash
git clone https://github.com/AMAhmednasr/DemoBlaze-AI-Agent-Test-Automation.git
```

Navigate to the project directory:

```bash
cd DemoBlaze-AI-Agent-Test-Automation
```

Install dependencies and compile:

```bash
mvn clean test-compile
```

## Running Tests

Run all tests:

```bash
mvn clean test
```

Run a specific test class:

```bash
mvn test -Dtest=YourTestClass
```

## Allure Reports

Generate the HTML report:

```bash
allure generate test-output/allure-results --clean -o Reports/allure-report
```

Open the report:

```bash
allure open Reports/allure-report
```

## Coding Guidelines

- Follow the Page Object Model design pattern.
- Reuse existing page objects and utilities.
- Use explicit waits instead of `Thread.sleep()`.
- Keep test data separate from test logic.
- Write clear and maintainable test cases.
- Avoid duplicating existing framework functionality.

## Author

**Ahmed Abdelmoneim**

- GitHub: [AMAhmednasr](https://github.com/AMAhmednasr)
- LinkedIn: https://www.linkedin.com/in/ahmed-abdelmoneim-/
