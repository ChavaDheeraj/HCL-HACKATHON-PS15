# SweetCart Automation Framework

SweetCart Automation Framework is a Java-based UI automation project for the Sweet Shop web application hosted at `https://sweetshop.netlify.app`. The framework uses Selenium WebDriver, TestNG, Maven, and Extent Reports to validate core customer journeys such as login, product browsing, basket access, and account verification.

## Project Overview

The goal of this project is to automate the major functional flows of the Sweet Shop application using a maintainable Page Object Model structure. The framework is organized so tests remain readable, reusable, and easy to extend with additional scenarios.

The current suite contains 8 executed test cases, and the latest generated TestNG output in the repository shows all 8 passing.

## Features Covered

- Login validation with multiple credential combinations
- Positive and negative login checks
- Product catalog visibility check
- Sweets page navigation
- Add-first-product flow
- Basket page access and checkout form entry
- Account page visibility validation
- Test execution reporting with Extent Reports
- Screenshot capture on test failure

## Technology Stack

- Java
- Selenium WebDriver
- TestNG
- Maven
- WebDriverManager
- Extent Reports

## Framework Design

The framework follows the Page Object Model approach.

- `BaseTest` handles browser setup and teardown
- `BasePage` provides common UI actions such as click, type, text retrieval, and explicit wait support
- Page classes model application screens and reusable page-level interactions
- Test classes focus on assertions and scenario flow
- `TestListener` integrates reporting and screenshot capture for failures

## Project Structure

```text
SweetCart-Application-main
|-- pom.xml
|-- testng.xml
|-- README.md
|-- Design_Document.md
|-- reports/
|-- screenshots/
|-- src/
|   |-- main/
|   |   |-- java/com/srm/
|   |   |   |-- base/
|   |   |   |-- listeners/
|   |   |   |-- pages/
|   |   |   `-- utils/
|   |   `-- resources/
|   |       `-- config.properties
|   `-- test/
|       `-- java/com/srm/tests/
|-- target/
`-- test-output/
```

## Implemented Test Modules

### `LoginTest`

- Uses a TestNG data provider
- Validates three successful logins
- Validates one unsuccessful login

### `ProductTest`

- Opens the Sweets catalog
- Verifies product cards are displayed

### `BasketTest`

- Navigates to the Sweets section
- Adds the first listed product
- Opens the basket page
- Enters checkout details
- Verifies the continue action remains available

### `AccountTest`

- Logs in with a valid account
- Verifies the account page is displayed

### `NavigationTest`

- Present in the suite but currently contains no functional assertions

## Configuration

Application settings are defined in `src/main/resources/config.properties`.

Current values:

- `browser=chrome`
- `baseUrl=https://sweetshop.netlify.app`
- `timeout=25`

Note that the current `BaseTest` implementation opens Chrome directly and hardcodes the application URL instead of reading these values dynamically.

## How To Run

### Prerequisites

- Java installed
- Maven installed
- Google Chrome installed
- Internet access to open the target application

### Execution Steps

1. Open the project in your IDE or terminal.
2. Navigate to `SweetCart-Application-main`.
3. Run the suite with:

```bash
mvn test
```

Or run the TestNG suite file:

```bash
testng.xml
```

## Reports And Outputs

- Extent report output: `reports/ExtentReport.html`
- TestNG output: `test-output/`
- Failure screenshots: `screenshots/`

## Current Strengths

- Simple and readable project layout
- Basic separation between test logic and page logic
- Data-driven login testing
- Reporting and screenshot support already integrated
- Maven-based dependency management

## Current Limitations

- `NavigationTest` is empty and does not validate navigation behavior
- `ProductTest` uses direct locators in the test instead of the page object
- `BaseTest` does not currently use `ConfigReader`
- Browser selection is not parameterized
- Basket form input is hardcoded
- Some locators rely on positional access and may be brittle
- No parallel execution strategy is defined

## Suggested Next Improvements

- Read browser, base URL, and timeout from `config.properties`
- Complete the navigation scenario
- Move remaining direct Selenium code from tests into page objects
- Add assertions for checkout success or form validation messages
- Add cross-browser support
- Add test data externalization
- Improve locator stability and remove duplicated field handling

## Conclusion

This project provides a solid starter automation framework for the Sweet Shop application. It already demonstrates the core Selenium automation structure and validates several business-critical user journeys. With a small amount of refinement, it can become a more scalable and interview-ready automation project.
