package com.seleniumpractice;


	
	import java.time.Duration;

	import org.openqa.selenium.By;
	import org.openqa.selenium.Dimension;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	//import io.github.bonigarcia.wdm.WebDriverManager;

	
	 //ImplicitWaitTimeout in Selenium WebDriver?
	 
	public class class13 {
		public static void main(String[] args) throws Exception {
			//WebDriverManager.chromedriver().setup();
			WebDriver driver = new ChromeDriver();
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
			driver.manage().window().setSize(new Dimension(1000, 1000));
			
			driver.get("https://www.hyrtutorials.com/p/waits-demo.html");
			driver.findElement(By.id("btn1")).click();
			driver.findElement(By.id("txt1")).sendKeys("HYR");
			
		}
	}


