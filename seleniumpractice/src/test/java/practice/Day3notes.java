package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day3notes {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();	    
		driver.get("https://the-internet.herokuapp.com/login");
	    Thread.sleep(2000); // pauses 2 seconds so you can see the page load

	    driver.findElement(By.id("username")).sendKeys("tomsmith");
	    Thread.sleep(2000); // pauses 2 seconds after typing

	    driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
	    Thread.sleep(2000);

	    driver.findElement(By.cssSelector("button[type='submit']")).click();
	    Thread.sleep(3000); // pauses 3 seconds before closing

	    driver.quit();
	}
		// TODO Auto-generated method stub

	}

//public static void slowDown(int seconds) {
   // try {
        //Thread.sleep(seconds * 1000L);
   // } catch (InterruptedException e) {
        //Thread.currentThread().interrupt();
   // }
//}
