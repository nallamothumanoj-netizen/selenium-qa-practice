package practice.tests;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import practice.pages.CartCheckoutPage;
import practice.pages.PaymentPage;
import practice.pages.ProductsPage;
public class CheckoutFlowTest extends BaseTest {
	@Test
    public void verifyEndToEndCheckoutFlow() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.openProductsPage();
        productsPage.addFirstProductToCart();

        CartCheckoutPage cartCheckoutPage = productsPage.clickViewCart();
        Assert.assertTrue(cartCheckoutPage.hasItemsInCart(), "Expected at least one product in the cart.");

        cartCheckoutPage.proceedToCheckout();

     // Click "Register / Login" inside the checkout pop-up if it shows up
        By modalLoginLink = By.cssSelector("#checkoutModal a[href='/login']");
        if (!driver.findElements(modalLoginLink).isEmpty()) {
            wait.until(ExpectedConditions.elementToBeClickable(modalLoginLink)).click();
        }

        // Now log in if we're on the login page
        if (driver.getCurrentUrl().contains("/login")) {
            driver.findElement(By.cssSelector("[data-qa='login-email']")).sendKeys("sunny.qa2026@example.com");
            // Use the exact password you signed up with
            driver.findElement(By.cssSelector("[data-qa='login-password']")).sendKeys("sunny123");
            driver.findElement(By.cssSelector("[data-qa='login-button']")).click();
            wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/login")));

            driver.get("https://automationexercise.com/view_cart");
            Assert.assertTrue(cartCheckoutPage.hasItemsInCart(), "Expected cart items to persist after login.");
            cartCheckoutPage.proceedToCheckout();
        }

        // Make sure we actually reached /checkout before typing the comment
        wait.until(ExpectedConditions.urlContains("/checkout"));

        PaymentPage paymentPage = cartCheckoutPage.enterCommentAndPlaceOrder("QA POM checkout verification");

        // Dummy/test payment values only — never use real card details
        paymentPage.completePayment("sunnyqa", "987456321456789", "311", "02", "2027");
        String confirmationText = paymentPage.getOrderPlacedText();
        Assert.assertTrue(
                confirmationText.toUpperCase().contains("ORDER PLACED"),
                "Unexpected confirmation heading: " + confirmationText
        );

        wait.until(ExpectedConditions.urlContains("/payment_done/"));
        Assert.assertTrue(driver.getCurrentUrl().contains("/payment_done/"), "Expected payment_done redirect URL.");
    }

}
