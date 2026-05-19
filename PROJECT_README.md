# SauceDemo Site Test Automation Project

A comprehensive Playwright-based test automation framework for the Sauce Labs Demo E-commerce website (https://www.saucedemo.com/).

## Project Structure

```
src/
├── main/
│   ├── java/org/example/saucedemo_site/
│   │   └── SauceDemoSiteApplication.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/org/example/saucedemo_site/
        ├── base/
        │   └── BaseTest.java (Contains setup/teardown for Playwright)
        ├── page/
        │   ├── LoginPage.java
        │   ├── InventoryPage.java
        │   ├── CartPage.java
        │   ├── infoPage.java (Customer information)
        │   ├── OverviewPage.java (Order review)
        │   ├── ConfirmationPage.java (Order confirmation)
        │   └── CheckoutPage.java
        ├── tests/
        │   ├── LoginTest.java (Login functionality tests)
        │   ├── NegativeLoginTest.java (Invalid credentials tests)
        │   ├── InventoryTest.java (Product inventory tests)
        │   ├── SortingAndFilteringTest.java (Product sorting tests)
        │   ├── CartTest.java (Shopping cart tests)
        │   ├── InfoTest.java (Customer info entry tests)
        │   └── EndToEndTest.java (Complete purchase flow tests)
        └── utils/
            ├── AssertionUtils.java (Common assertions)
            └── TestDataUtils.java (Test data constants)
```

## Test Coverage

### 1. **Login Tests** (LoginTest.java)
- Valid user login with credentials
- Login page element visibility
- Navigation after successful login

### 2. **Negative Login Tests** (NegativeLoginTest.java)
- Invalid credentials handling
- Empty username/password
- Locked out user handling

### 3. **Inventory Tests** (InventoryTest.java)
- Add single item to cart
- Add multiple items to cart
- Navigate to cart
- Verify product display

### 4. **Sorting & Filtering Tests** (SortingAndFilteringTest.java)
- Default sorting (A to Z)
- Price-based sorting
- Product count verification
- Price display validation

### 5. **Cart Tests** (CartTest.java)
- Cart workflow (add, view, remove)
- Continue shopping functionality
- Remove item from cart
- Checkout navigation

### 6. **Checkout Tests** (InfoTest.java)
- Customer information entry
- Continue to order review
- Order completion flow

### 7. **End-to-End Tests** (EndToEndTest.java)
- Complete purchase flow (login to confirmation)
- Multi-item purchase
- Cart operations before checkout

## Supported Test Users

- `standard_user` - Standard user with full access
- `locked_out_user` - User account that cannot login
- `problem_user` - User for testing problem scenarios
- `performance_glitch_user` - User for performance testing
- `error_user` - User for error testing
- `visual_user` - User for visual testing

**Password for all users:** `secret_sauce`

## Running the Tests

### Run All Tests
```bash
mvn clean test
```

### Run Specific Test Suite
```bash
mvn test -Dtest=LoginTest
```

### Run with TestNG Configuration
```bash
mvn test -DsuiteXmlFile=testNG.xml
```

### Run Parallel Tests
The testNG.xml is configured to run tests in parallel (thread-count=2)

## Test Data

All test data is centralized in `TestDataUtils.java`:
- Valid credentials
- User information (name, postal code)
- Base URLs for different pages

## Page Object Model

The framework uses Page Object Model (POM) pattern with separate page classes for each page:
- Each page class encapsulates elements and actions for that page
- Methods are self-explanatory and reusable
- Locators are private and maintained in one place

## Assertions

Common assertions are provided in `AssertionUtils.java`:
- `assertPageTitle()` - Verify page title
- `assertUrlContains()` - Verify URL contains expected text
- `assertElementVisible()` - Verify element is visible
- `assertElementNotVisible()` - Verify element is not visible
- `assertTextContent()` - Verify text content
- `assertElementCount()` - Verify element count

## Framework Setup

- **Language:** Java
- **Browser Automation:** Playwright
- **Test Framework:** TestNG / JUnit 5
- **Build Tool:** Maven
- **Java Version:** 17

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- Modern web browser (Chrome/Chromium)

## Installation & Setup

1. Clone the repository
2. Navigate to project directory
3. Run `mvn clean install` to install dependencies
4. Run tests using Maven commands

## Browser Configuration

Tests run in headless mode by default. To run in non-headless mode, modify `BaseTest.java`:

```java
browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
```

## Future Enhancements

- Add screenshot capture on test failure
- Implement retry logic for flaky tests
- Add performance metrics collection
- Expand test coverage for edge cases
- Add API testing alongside UI tests
- Implement test reporting with ExtentReports
- Add visual regression testing

## Contributors

- QA Automation Team

## Notes

- All tests use the official Sauce Labs demo website
- No authentication is required for the test users
- Tests are designed to be independent and can run in any order
- Browser window is closed after each test (configurable in BaseTest)
