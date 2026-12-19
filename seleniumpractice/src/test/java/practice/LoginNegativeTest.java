package practice;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginNegativeTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            // 1. Open login page
            driver.get("https://the-internet.herokuapp.com/login");

            // 2. Enter valid username and invalid password
            WebElement usernameField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("username"))
            );
            usernameField.clear();
            usernameField.sendKeys("tomsmith");

            WebElement passwordField = driver.findElement(By.id("password"));
            passwordField.clear();
            passwordField.sendKeys("WrongPassword123!");

            // 3. Submit form
            driver.findElement(By.cssSelector("button[type='submit']")).click();

            // 4. Verify error flash message
            WebElement flashMsg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("flash"))
            );
            String cleanMessage = flashMsg.getText().split("\n")[0].trim();
            System.out.println("Actual Flash: " + cleanMessage);

            String expectedText = "Your password is invalid!";
            if (cleanMessage.contains(expectedText)) {
                System.out.println("PASS: Negative test verified expected error.");
            } else {
                System.out.println("FAIL: Unexpected message -> " + cleanMessage);
            }

            // 5. Verify user stays on /login page
            System.out.println("Current URL: " + driver.getCurrentUrl());
        } finally {
            driver.quit();
        }
    }


	}


