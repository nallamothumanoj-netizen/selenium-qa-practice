package practice.pages;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPromoPage {

	private final WebDriver driver;
    private final WebDriverWait wait;

    private final By promoInput = By.id("promo-input");
    private final By applyPromoBtn = By.id("apply-promo-btn");
    private final By promoMessage = By.id("promo-message");
    private final By finalTotal = By.id("final-total");

    public CheckoutPromoPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openMockCheckout(String fileUrl) {
        driver.get(fileUrl);
    }

    public void applyPromoCode(String code) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(promoInput));
        input.clear();
        input.sendKeys(code);
        wait.until(ExpectedConditions.elementToBeClickable(applyPromoBtn)).click();
    }

    public String getPromoMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(promoMessage)).getText().trim();
    }

    public String getFinalTotal() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(finalTotal)).getText().trim();
    }
}
