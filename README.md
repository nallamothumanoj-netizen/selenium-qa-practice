# Selenium WebDriver & TestNG QA Automation Practice

End-to-end UI test automation suite built with **Java**, **Selenium WebDriver**, **TestNG**, and the **Page Object Model (POM)** design pattern.

## Automated Flows

### 1. Authentication Flow (`the-internet.herokuapp.com`)
* **Pages:** `BaseTest`, `LoginPage`, `SecureAreaPage`
* **Tests:** `LoginTestNG`, `LoginPomTest`, `LoginNegativeTest`

### 2. E-Commerce Checkout Flow (`automationexercise.com`)
* **Pages:** `ProductsPage`, `CartCheckoutPage`, `PaymentPage`
* **Test:** `CheckoutFlowTest` (Product selection -> Cart verification -> Login -> Checkout -> Payment confirmation)
* **Suite Runner:** `testng.xml`
