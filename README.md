# Selenium WebDriver & TestNG QA Automation Practice

End-to-end UI test automation suite built with **Java**, **Selenium WebDriver**, **TestNG**, and the **Page Object Model (POM)** design pattern.

## Automated Flows

### 1. Authentication Flow (`the-internet.herokuapp.com`)
*  **Pages:** `LoginPage`, `SecureAreaPage`
*  **Tests:** `LoginTestNG`, `LoginNegativeTest`
*  **Base / Setup:** `BaseTest` (shared ChromeOptions & teardown)


### 2. E-Commerce Checkout Flow (`automationexercise.com`)
* **Pages:** `ProductsPage`, `CartCheckoutPage`, `PaymentPage`
* **Test:** `CheckoutFlowTest` (Product selection -> Cart verification -> Login -> Checkout -> Payment confirmation)
* **Suite Runner:** `testng.xml`

### Promo Checkout Automation (POM + TestNG)
* **Page Object:** `src/test/java/practice/pages/CheckoutPromoPage.java`
* **Test Class:** `src/test/java/practice/tests/PromoCheckoutTest.java` (`SAVE20` subtotal-only discount, invalid code rejection, trim/case normalization)
* **Mock Page:** `src/test/resources/mock-checkout.html`
* **Suite Note:** `TestAttributesDemo` contains an intentional failure/skip demo in the full regression run.

# Selenium TestNG Automation Framework

Page Object Model (POM) based UI automation framework using Java, Selenium, TestNG, and Maven.

## Tech Stack
- Java 25
- Selenium 4.19.0
- TestNG 7.10.2
- Maven

## Key Features
- Page Object Model for Web Tables (`WebTablesPage`, `WebTablesTest`)
- Data-driven testing with TestNG `@DataProvider`
- Failure screenshot capture via `ITestListener` (`TestListener`)
- Suite execution support using `testng.xml`

## How to Run
- In Eclipse: Right-click project -> **Run As -> Maven test**
- Single class via TestNG: Right-click `WebTablesTest.java` -> **Run As -> TestNG Test**
