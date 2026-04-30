# SweetCart Automation Framework Design Document

## 1. Purpose

This document defines the design, structure, test scope, and improvement plan for the SweetCart Automation Framework. The framework is intended to automate important functional workflows of the Sweet Shop web application and provide maintainable UI test coverage using Java, Selenium WebDriver, and TestNG.

## 2. Problem Statement

Manual testing of repeated user journeys such as login, product browsing, basket access, and account verification is time-consuming and error-prone. The project addresses this by introducing a reusable automation framework that supports repeatable execution, structured test design, reporting, and failure evidence capture.

## 3. Objectives

- Automate high-priority end-to-end UI flows
- Keep the codebase maintainable through Page Object Model design
- Support repeatable regression testing
- Produce execution reports for quick analysis
- Capture screenshots for debugging failed runs

## 4. Application Under Test

- Application name: Sweet Shop web application
- Target URL: `https://sweetshop.netlify.app`
- Interface type: Browser-based web application
- Test focus: Core customer-facing workflows

## 5. Scope

### In Scope

- Login behavior validation
- Account page validation after successful login
- Product page accessibility and product visibility
- Basket page access
- Entry of checkout-related form data
- Basic suite reporting and screenshot capture

### Out Of Scope

- API testing
- Performance testing
- Security testing
- Database validation
- Visual regression testing
- CI/CD pipeline integration

## 6. Architecture

The framework is built using layered automation components.

### Base Layer

- `BaseTest.java`
  - Starts and closes the browser for each test method
  - Maximizes the browser window
  - Opens the application
  - Applies implicit wait

- `BasePage.java`
  - Centralizes common page actions
  - Provides explicit wait-backed helper methods
  - Reduces repeated Selenium interaction code

### Page Layer

The page classes represent screens or functional areas in the application.

- `LoginPage.java`
- `HomePage.java`
- `SweetsPage.java`
- `ProductPage.java`
- `BasketPage.java`
- `AccountPage.java`

Each page object stores locators and methods that model user actions on that page.

### Test Layer

The test layer contains executable business scenarios.

- `LoginTest.java`
- `ProductTest.java`
- `BasketTest.java`
- `AccountTest.java`
- `NavigationTest.java`

### Utility And Support Layer

- `ConfigReader.java`
- `ExtentManager.java`
- `ScreenshotUtil.java`
- `TestListener.java`

These classes support configuration access, reporting, failure handling, and screenshot generation.

## 7. Design Pattern

The project uses the Page Object Model pattern.

Benefits of this approach:

- Better separation of concerns
- Easier test maintenance
- Reduced locator duplication
- Improved code readability
- Easier extension for future scenarios

## 8. Execution Flow

The execution flow for a typical test is:

1. TestNG starts the test method.
2. `BaseTest` launches Chrome and opens the application.
3. The test instantiates the required page objects.
4. Page methods execute user actions.
5. Assertions validate expected behavior.
6. `TestListener` records pass or failure information.
7. On failure, a screenshot is captured.
8. `BaseTest` closes the browser.

## 9. Test Coverage

### Login Coverage

- Valid login with `fiveorders@sweetshop.local`
- Valid login with `twoorders@sweetshop.local`
- Valid login with `oneorder@sweetshop.local`
- Invalid login with `wrong@test.com`

### Product Coverage

- Sweets page can be opened
- Product cards are visible

### Basket Coverage

- User can navigate to basket
- Basket page title is displayed
- User can enter checkout details
- Continue button remains visible after form completion

### Account Coverage

- Account page becomes visible after successful login

### Navigation Coverage

- Test file exists but no navigation assertions are currently implemented

## 10. Current Project Structure

```text
src/
|-- main/
|   |-- java/com/srm/base/
|   |-- java/com/srm/listeners/
|   |-- java/com/srm/pages/
|   |-- java/com/srm/utils/
|   `-- resources/config.properties
`-- test/
    `-- java/com/srm/tests/
```

## 11. Dependencies

Defined in `pom.xml`:

- Selenium Java
- TestNG
- WebDriverManager
- Apache POI
- Log4j API and Core
- SLF4J Simple
- Extent Reports

## 12. Design Observations

The project already demonstrates the expected base automation structure, but some areas are only partially aligned with the intended design.

### What Is Working Well

- Clear package separation
- POM structure is present
- Data-driven login execution
- Suite-level reporting support
- Failure screenshot support

### Gaps In The Current Design

- `BaseTest` does not consume configuration values from `ConfigReader`
- `ProductTest` bypasses `ProductPage` and uses raw Selenium locators directly
- `NavigationTest` is incomplete
- Basket page first name and last name use the same locator ID and rely on indexed access
- Checkout validation is shallow because the scenario does not assert a final success state
- Browser choice is fixed to Chrome

## 13. Risks

- Brittle locators may break when the UI changes
- Hardcoded test data may reduce reusability
- No parallel-safe driver management is implemented
- The suite depends on the availability and stability of the public target website
- Implicit and explicit wait strategy is only partially standardized

## 14. Improvement Plan

### Phase 1: Stabilization

- Use `ConfigReader` in `BaseTest`
- Replace hardcoded URL and timeout values
- Refactor direct test locators into page objects
- Add real assertions to `NavigationTest`

### Phase 2: Maintainability

- Externalize more test data
- Improve locator naming and consistency
- Remove field indexing where possible
- Standardize waits and page transitions

### Phase 3: Coverage Expansion

- Add logout testing
- Add negative basket and checkout scenarios
- Add validations for messages, totals, and navigation links
- Add account data verification

### Phase 4: Execution Readiness

- Add cross-browser execution support
- Add command-line environment selection
- Prepare the suite for CI execution

## 15. Recommended Future Test Scenarios

- Logout flow validation
- Empty basket validation
- Invalid checkout form submission
- Product price and name verification
- Multi-product basket behavior
- Broken-link or menu navigation coverage

## 16. Conclusion

The SweetCart Automation Framework is a functional Selenium-based automation project with a good foundational structure. It successfully demonstrates core UI automation concepts including Page Object Model, data-driven testing, reporting, and screenshot capture. The current implementation is suitable as a working regression starter framework and can be strengthened further through configuration-driven execution, richer assertions, and improved page abstraction.
