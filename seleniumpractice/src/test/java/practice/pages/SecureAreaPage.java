package practice.pages;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SecureAreaPage {
	private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators
    private final By flashMessage = By.id("flash");
    private final By logoutButton = By.cssSelector("a[href='/logout']");

    public SecureAreaPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getFlashMessage() {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(flashMessage));
        return el.getText().split("\n")[0].trim();
    }

    public LoginPage clickLogout() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(logoutButton));
        btn.click();
        return new LoginPage(driver);
    }
}


