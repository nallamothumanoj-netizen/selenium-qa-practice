package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Day1SeleniumBasics {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//step 1: Launch Chrome browser
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		
		//step 2 : set up explicit wait ( up to 10 seconds)
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            // Step 3: Open target page and verify title
            driver.get("https://the-internet.herokuapp.com/login");
            System.out.println("Page Title: " + driver.getTitle());

            // Step 4: Locate fields and enter credentials
            WebElement usernameField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("username"))
            );
            usernameField.clear();
            usernameField.sendKeys("tomsmith");

            driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");

            // Step 5: Click login button
            driver.findElement(By.cssSelector("button[type='submit']")).click();

            // Step 6: Verify flash message after navigation
            WebElement flashMsg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("flash"))
            );
            //System.out.println("Login Status: " + flashMsg.getText());
            System.out.println("Login Status: " + flashMsg.getText().split("\n")[0].trim());
            
            // Step 7: Practice Dropdown selection on another page
            driver.get("https://the-internet.herokuapp.com/dropdown");
            WebElement dropdownEl = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("dropdown"))
            );
            Select dropdown = new Select(dropdownEl);
            dropdown.selectByVisibleText("Option 1");
            System.out.println("Selected Option: " + dropdown.getFirstSelectedOption().getText());

        } finally {
            // Step 8: Always close browser cleanly   
            driver.quit();
        }
    }
	
}
