package practice.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartCheckoutPage {
	private final WebDriver driver;
    private final WebDriverWait wait;

    private final By cartTableRows = By.cssSelector("#cart_info_table tbody tr");
    private final By proceedToCheckoutBtn = By.cssSelector("a.check_out");
    private final By commentBox = By.name("message");
    private final By placeOrderBtn = By.cssSelector("a[href='/payment']");

    public CartCheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean hasItemsInCart() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartTableRows));
        return !driver.findElements(cartTableRows).isEmpty();
    }

    public void proceedToCheckout() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(proceedToCheckoutBtn));
        btn.click();
    }

    public PaymentPage enterCommentAndPlaceOrder(String comment) {
        WebElement commentField = wait.until(ExpectedConditions.visibilityOfElementLocated(commentBox));
        commentField.clear();
        commentField.sendKeys(comment);

        WebElement placeOrder = wait.until(ExpectedConditions.elementToBeClickable(placeOrderBtn));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", placeOrder);
        placeOrder.click();
        return new PaymentPage(driver);
    }

}
