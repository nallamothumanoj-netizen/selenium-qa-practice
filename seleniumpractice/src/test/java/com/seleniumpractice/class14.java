package com.seleniumpractice;



	import java.util.Set;


	import org.openqa.selenium.By;
	import org.openqa.selenium.Dimension;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;



	//import io.github.bonigarcia.wdm.WebDriverManager;


	 // Explicit Wait in Selenium WebDriver?
	 
	public class class14 {
		public static void main(String[] args) throws Exception {
			//WebDriverManager.chromedriver().setup();
			WebDriver driver = new ChromeDriver();
			//driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
			driver.manage().window().setSize(new Dimension(1000, 1000));
			
			//WebDriverWait wait = new WebDriverWait(driver, 10, 5000);
			//FluentWait<WebDriver> wait1 = new FluentWait<WebDriver>(driver);
			//wait1.withTimeout(Duration.ofSeconds(10));
			
			driver.get("https://testproject.io/");
			String parentWindow = driver.getWindowHandle();
			driver.findElement(By.linkText("Login")).click();
			Set<String> windowHandles = driver.getWindowHandles();
			for (String windowHandle : windowHandles) {
				if(!windowHandle.equals(parentWindow)) {
					driver.switchTo().window(windowHandle);
					//Function<WebDriver, Boolean> f = new Function<WebDriver, Boolean>() {
						//@Override
						//public Boolean apply(WebDriver webDriver) {
							//return webDriver.findElement(By.id("username")).isDisplayed();
						}
					};
					//wait1.until(f);
					//wait1.until(d->d.findElement(By.id("username")).isDisplayed());
					//wait1.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
					driver.findElement(By.id("username")).sendKeys("HYR Tutorials");
				}
			
		}
	


