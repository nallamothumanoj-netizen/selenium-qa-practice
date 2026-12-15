package com.seleniumpractice;

		import java.time.Duration;

// TODO Auto-generated method stub
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;
		//import io.github.bonigarcia.wdm.WebDriverManager;

		 //How to handle the links,buttons,radio buttons and checkboxes using selenium webdriver?
		 //js.executeScript("window.scrollBy(0,1000)");
		public class class4 {
			public static void main(String[] args) throws Exception {
				//WebDriverManager.chromedriver().setup();
				//System.setProperty("WebDriver.chrome.driver", "./Resources/chrome.exe");
				WebDriver driver = new ChromeDriver();
				driver.manage().window().maximize();
				driver.get("https://www.hyrtutorials.com/p/basic-controls.html");
				Thread.sleep(3000);
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("window.scrollBy(0,5000)", "");
				driver.findElement(By.id("femalerb")).click();
				Thread.sleep(3000);
				driver.findElement(By.id("englishchbx")).click();
				Thread.sleep(3000);
				WebElement hindiChk = driver.findElement(By.id("hindichbx"));
				hindiChk.click(); // check
				Thread.sleep(3000);
				if(hindiChk.isSelected())
					hindiChk.click(); //uncheck
				Thread.sleep(3000);
				 // Wait for the overlaying element to be clickable
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		        WebElement overlayingElement = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("div.grippy-host")));

		        // If the overlaying element is covering the button, move it out of the way
		        if (overlayingElement.isDisplayed()) {
		            Actions actions = new Actions(driver);
		            actions.moveToElement(overlayingElement, -100, -100).perform();
			
				driver.findElement(By.id("registerbtn")).click();
				
				System.out.println(driver.findElement(By.id("msg")).getText());
				Thread.sleep(3000);
				driver.findElement(By.linkText("Click here to navigate to the home page")).click();
				
			}
		

			}
		}


