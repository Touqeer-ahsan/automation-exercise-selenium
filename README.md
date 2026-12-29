# Automation Exercise - Selenium Test Automation Framework

UI test automation for the practice e-commerce site [automationexercise.com](https://automationexercise.com),
built with **Java, Selenium WebDriver, TestNG and Maven** using the **Page Object Model**.

## What it covers

18 test cases (22 test runs, because TC12 and TC13 are data-driven) across five modules.
The full test case document (steps, test data, expected results) is in
[`docs/Automation_Exercise_Test_Cases.xlsx`](docs/Automation_Exercise_Test_Cases.xlsx).

| Module | Test cases | What is verified |
|---|---|---|
| Smoke | TC01 | Home page loads, Login page is reachable |
| Authentication | TC02 - TC05, TC12 | Register, delete account, login, logout, wrong credentials, duplicate email, data-driven invalid logins |
| Products | TC06 - TC08, TC13, TC14 | All Products page, search (valid, unknown, data-driven), product detail page |
| Cart | TC09 - TC11, TC15 | Add to cart, quantity and total calculation, remove item, quantity chosen on product page |
| Checkout | TC16 - TC18 | Guest checkout prompt, address and order review, end-to-end order placement |

## Tech stack

- Java 17+
- Selenium WebDriver 4.55 (drivers are managed automatically by Selenium Manager)
- TestNG 7.12
- ExtentReports 5.1 (HTML report)
- Maven (Surefire plugin runs `testng.xml`)

## Framework design

- **Page Object Model**: every page has its own class holding its locators and actions. Page methods return the next page object, so tests read like a user journey.
- **BasePage**: common helpers (click, type, select, read text) built on explicit waits. If an ad or popup intercepts a click, it falls back to a JavaScript click.
- **BaseTest**: opens and closes the browser around every test. Ad domains are blocked at browser level to keep tests stable. Supports headless mode.
- **Data-driven tests**: TestNG `@DataProvider` is used for invalid login combinations (TC12) and product search (TC13).
- **Listener and reporting**: `TestListener` writes every result to an HTML report and, on failure, saves a screenshot and embeds it in the report.
- **Independent tests**: each test creates its own user with a unique email and deletes the account at the end.

## Project structure

```
automation-exercise-tests
├── pom.xml
├── testng.xml
├── docs/Automation_Exercise_Test_Cases.xlsx
└── src/test/java
    ├── base/BaseTest.java
    ├── pages/        (BasePage, HomePage, LoginPage, SignupPage, AccountStatusPage,
    │                  ProductsPage, ProductDetailPage, CartPage, CheckoutPage,
    │                  PaymentPage, OrderConfirmationPage)
    ├── tests/        (HomeTest, AuthTest, ShoppingTest, CheckoutTest)
    └── utils/        (DataUtil, ExtentManager, ScreenshotUtil, TestListener)
```

## How to run

Prerequisites: JDK 17 or newer, Maven, Google Chrome.

```bash
# run the full suite (testng.xml)
mvn test

# run without opening a browser window
mvn test -Dheadless=true
```

In Eclipse: right-click `testng.xml` and choose **Run As > TestNG Suite**.

## Reports

After a run, open `reports/ExtentReport.html` in a browser. Failure screenshots are also saved in the `screenshots/` folder.

## Notes

- The test site shows third-party ads. Ad domains are blocked in `BaseTest`, but on a slow network an occasional test can still fail because of an ad or a slow page. Re-running the test usually clears it.
- Test data (user name, address, dummy card number) is dummy data meant for the practice site only.
