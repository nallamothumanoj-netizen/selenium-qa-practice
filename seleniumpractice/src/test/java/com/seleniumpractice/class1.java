package com.seleniumpractice;





//import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class class1 {


	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		//System.setProperty("WebDriver.chrome.driver", "./Resources/chrome.exe");
		//WebDriverManager.chromedriver().proxy("").setup();
		//WebDriverManager.chromedriver().setup();

		WebDriver driver = new ChromeDriver();
// driver.get("https://www.google.com/");
driver.get("https://practicetestautomation.com/practice-test-login/");
 driver.manage().window().maximize();
 driver.findElement(By.id("username")).sendKeys("student");
 driver.findElement(By.id("password")).sendKeys("Password123");
 driver.findElement(By.id("submit")).click();
 //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
// driver.findElement(By.id("ti6dpd")).sendKeys("gmail");
  //driver.findElement(By.name("btnK")).click();
 // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//driver.findElement(By.className("gb_A")).click();
 //Thread.sleep(5000);
 //driver.findElement(By.className("VfPpkd-vQzf8d")).click();
// driver.findElement(By.xpath("//*[@id=\"identifierNext\"]/div/button/span")).click();
 //driver.navigate().back();



	}

}
