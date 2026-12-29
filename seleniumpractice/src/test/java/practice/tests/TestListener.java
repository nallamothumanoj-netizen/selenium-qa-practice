package practice.tests;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;


import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class TestListener implements ITestListener {
	
	@Override
    public void onTestFailure(ITestResult result) {
        Object testClass = result.getInstance();
        if (!(testClass instanceof BaseTest)) {
            return;
        }
        WebDriver driver = ((BaseTest) testClass).driver; 
        if (!(driver instanceof TakesScreenshot)) {
            return;
        }
        try {
            byte[] bytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Path outDir = Paths.get("test-output", "screenshots");
            Files.createDirectories(outDir);
            String fileName = result.getName() + "_" + System.currentTimeMillis() + ".png";
            Files.write(outDir.resolve(fileName), bytes);
        } catch (Exception e) {
            System.out.println("Screenshot failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}


