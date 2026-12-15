package com.seleniumpractice;


		import java.time.Duration;

// TODO Auto-generated method stub
		
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;
		import org.openqa.selenium.interactions.Actions;
		import org.openqa.selenium.JavascriptExecutor;
		import org.openqa.selenium.support.ui.ExpectedConditions;
		import org.openqa.selenium.support.ui.WebDriverWait;
		public class class22 {

			public static void main(String[] args) throws Exception {

		
		        // Set the path to the chromedriver executable
				System.setProperty("WebDriver.chrome.driver", "./Resources/chrome.exe");

		        // Initialize ChromeDriver
		        WebDriver driver = new ChromeDriver();

		        // Navigate to the webpage
		        driver.get("https://example.com");

		        // Wait for the overlaying element to be clickable
		        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		        WebElement overlayingElement = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("div.grippy-host")));

		        // If the overlaying element is covering the button, move it out of the way
		        if (overlayingElement.isDisplayed()) {
		            Actions actions = new Actions(driver);
		            actions.moveToElement(overlayingElement, -100, -100).perform();
		        }

		        // Find and click the button
		        WebElement button = driver.findElement(By.id("registerbtn"));
		        try {
		            button.click();
		        } catch(org.openqa.selenium.ElementClickInterceptedException e) {
		            // If the button click is intercepted, use JavaScript to click it
		            JavascriptExecutor executor = (JavascriptExecutor) driver;
		            executor.executeScript("arguments[0].click();", button);
		        }

		        // Close the browser
		        driver.quit();
		    }
		


	}


