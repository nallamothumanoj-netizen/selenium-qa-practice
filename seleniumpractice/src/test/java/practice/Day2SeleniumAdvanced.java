package practice;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Day2SeleniumAdvanced {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Actions actions = new Actions(driver);

        try {
            // Step 1: Handle JavaScript Alert
            driver.get("https://the-internet.herokuapp.com/javascript_alerts");
            driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();

            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Alert Text: " + alert.getText());
            alert.accept();

            // Step 2: Handle Mouse Hover
            driver.get("https://the-internet.herokuapp.com/hovers");
            WebElement firstAvatar = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".figure"))
            );
            actions.moveToElement(firstAvatar).perform();

            WebElement profileLink = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".figure .figcaption a"))
            );
            System.out.println("Revealed Link Text: " + profileLink.getText());

            // Step 3: Handle Multiple Windows / Tabs
            driver.get("https://the-internet.herokuapp.com/windows");
            String mainWindow = driver.getWindowHandle();
            driver.findElement(By.linkText("Click Here")).click();

            wait.until(ExpectedConditions.numberOfWindowsToBe(2));
            Set<String> allWindows = driver.getWindowHandles();
            for (String handle : allWindows) {
                if (!handle.equals(mainWindow)) {
                    driver.switchTo().window(handle);
                    break;
                }
            }
            System.out.println("New Tab Heading: " + driver.findElement(By.tagName("h3")).getText());

            // Switch back to main window
            driver.switchTo().window(mainWindow);
            System.out.println("Back to Main Window Title: " + driver.getTitle());

            // Step 4: Capture Screenshot
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(
                srcFile.toPath(),
                Path.of("target/day3_screenshot.png"),
                StandardCopyOption.REPLACE_EXISTING
            );
            System.out.println("Saved screenshot to target/day2_screenshot.png");

        } finally {
            driver.quit();
        }
    }
}
	


