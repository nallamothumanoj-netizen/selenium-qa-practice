package practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Day2ExtraTopics {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            // 1. Checkboxes (Checking state with isSelected)
            driver.get("https://the-internet.herokuapp.com/checkboxes");
            List<WebElement> checkboxes = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("#checkboxes input"))
            );
            WebElement firstCheckbox = checkboxes.get(0);
            if (!firstCheckbox.isSelected()) {
                firstCheckbox.click();
            }
            System.out.println("Checkbox 1 Selected: " + firstCheckbox.isSelected());

            // 2. iFrames (Switch into frame -> interact -> switch back)
            driver.get("https://the-internet.herokuapp.com/iframe");
            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("mce_0_ifr")));
            WebElement editorBody = driver.findElement(By.id("tinymce"));
            System.out.println("Inside iFrame Text: " + editorBody.getText());
            // Always return to the main page after finishing inside an iframe
            driver.switchTo().defaultContent();

            // 3. Web Tables (Read rows and cells dynamically)
            driver.get("https://the-internet.herokuapp.com/tables");
            List<WebElement> rows = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("#table1 tbody tr"))
            );
            System.out.println("Total Rows in Table 1: " + rows.size());

            for (WebElement row : rows) {
                List<WebElement> cols = row.findElements(By.tagName("td"));
                String lastName = cols.get(0).getText();
                String email = cols.get(2).getText();
                String dueAmount = cols.get(3).getText();
                System.out.println(lastName + " | " + email + " | " + dueAmount);
            }

            // 4. JavaScriptExecutor (Scroll down & click via JS)
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
            System.out.println("Scrolled to bottom using JavaScriptExecutor");

            WebElement table2Heading = driver.findElement(By.xpath("//h4[text()='Example 2']"));
            js.executeScript("arguments[0].scrollIntoView(true);", table2Heading);
            System.out.println("Scrolled directly to: " + table2Heading.getText());

        } finally {
            driver.quit();
        }
    }

	}


