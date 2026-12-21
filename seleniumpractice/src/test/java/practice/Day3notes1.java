package practice;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Day3notes1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // 1. Implicit Wait (Duration.ofSeconds వాడాలి - Selenium 4 standard)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // 2. Explicit Wait (WebDriverWait + Duration.ofSeconds)
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://the-internet.herokuapp.com/login");

        // Username కనిపించే వరకు స్మార్ట్‌గా వెయిట్ చేసి టైప్ చేస్తుంది
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")))
            .sendKeys("tomsmith");

        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");

        // Login బటన్ క్లిక్ చేయడానికి సిద్ధంగా ఉన్నప్పుడు క్లిక్ చేస్తుంది
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']")))
            .click();

        driver.quit();
    }


	}


