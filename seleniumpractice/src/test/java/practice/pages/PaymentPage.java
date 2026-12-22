package practice.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PaymentPage {
	private final WebDriver driver;
    private final WebDriverWait wait;

    private final By nameOnCard = By.name("name_on_card");
    private final By cardNumber = By.name("card_number");
    private final By cvc = By.name("cvc");
    private final By expiryMonth = By.name("expiry_month");
    private final By expiryYear = By.name("expiry_year");
    private final By payAndConfirmBtn = By.id("submit");
    private final By orderPlacedHeading = By.cssSelector("[data-qa='order-placed']");

    public PaymentPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void completePayment(String name, String number, String cvcCode, String month, String year) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameOnCard)).sendKeys(name);
        driver.findElement(cardNumber).sendKeys(number);
        driver.findElement(cvc).sendKeys(cvcCode);
        driver.findElement(expiryMonth).sendKeys(month);
        driver.findElement(expiryYear).sendKeys(year);
        driver.findElement(payAndConfirmBtn).click();
    }

    public String getOrderPlacedText() {
        WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(orderPlacedHeading));
        return heading.getText().trim();
    }

}
