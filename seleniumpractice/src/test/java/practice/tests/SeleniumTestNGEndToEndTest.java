package practice.tests;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

public class SeleniumTestNGEndToEndTest {
	WebDriver driver;
    WebDriverWait wait;

    @Parameters({"browser", "appUrl"})
    @BeforeMethod
    public void launchBrowser(
            @Optional("chrome") String browser,
            @Optional("https://the-internet.herokuapp.com/login") String url) {
        if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } else {
            driver = new ChromeDriver();
        }
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get(url);
        System.out.println("Launched " + browser + " and navigated to " + url);
    }

    @DataProvider(name = "loginDataSet")
    public Object[][] provideLoginData() {
        return new Object[][] {
            {"qa_manoj", "Valid@123", "VALID"},//tomsmith", "SuperSecretPassword!
            {"qa_manoj", "Wrong@999", "INVALID"},
            {"locked_user", "Valid@123", "INVALID"}
        };
    }

    @Test(dataProvider = "loginDataSet")
    public void verifyUserLoginScenarios(String username, String password, String expectedType) {
        WebElement userBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
        userBox.clear();
        userBox.sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();

        if ("VALID".equals(expectedType)) {
            WebElement welcomeMsg = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h1.welcome-banner")));
            Assert.assertTrue(welcomeMsg.isDisplayed(), "Dashboard welcome banner should be visible!");
            System.out.println("PASS [VALID]: User '" + username + "' logged into Dashboard.");
        } else {
            WebElement errorAlert = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".alert, .flash")));
            Assert.assertTrue(errorAlert.isDisplayed(), "Error alert should be visible!");
            System.out.println("PASS [INVALID]: Error alert verified for user '" + username + "'.");
        }
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed cleanly.");
        }
    }

}
