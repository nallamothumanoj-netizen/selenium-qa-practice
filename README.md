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
