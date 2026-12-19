package practice;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Loginlocatorspractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            driver.get("https://the-internet.herokuapp.com/login");

            // 1. Username (ID) & Relative Locator for Password (below username)
            WebElement usernameInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("username"))
            );
            WebElement passwordInput = driver.findElement(
                RelativeLocator.with(By.tagName("input")).below(usernameInput)
            );

            usernameInput.sendKeys("tomsmith");
            passwordInput.sendKeys("SuperSecretPassword!");

            // 2. Tag Name (count input boxes on page)
            List<WebElement> inputs = driver.findElements(By.tagName("input"));
            System.out.println("Total input fields: " + inputs.size());

            // 3. CSS Selector for Login button
            driver.findElement(By.cssSelector("button[type='submit']")).click();

            // 4. Verify flash message
            WebElement flash = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("flash"))
            );
            System.out.println("Flash: " + flash.getText().split("\n")[0].trim());

            // 5. Link Text & Partial Link Text check (after navigating back to login)
            driver.get("https://the-internet.herokuapp.com/login");
            WebElement byLinkText = driver.findElement(By.linkText("Elemental Selenium"));
            WebElement byPartial = driver.findElement(By.partialLinkText("Elemental"));
            WebElement byXpathBtn = driver.findElement(By.xpath("//button[@type='submit']"));

            System.out.println("LinkText href: " + byLinkText.getAttribute("href"));
            System.out.println("PartialLinkText text: " + byPartial.getText());
            System.out.println("XPath button text: " + byXpathBtn.getText().trim());
        } finally {
            driver.quit();
        }
    }

	}


