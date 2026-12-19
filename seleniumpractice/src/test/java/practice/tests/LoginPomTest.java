package practice.tests;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import practice.pages.LoginPage;
import practice.pages.SecureAreaPage;

import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.chrome.ChromeOptions;

public class LoginPomTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 1. Chrome password save/update popups ఆపడానికి settings
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--disable-save-password-bubble");
		WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        try {
            LoginPage loginPage = new LoginPage(driver);

            //Test 1: Positive Login
          // loginPage.open();
           // loginPage.loginAs("tomsmith", "SuperSecretPassword!");
          //  String successFlash = loginPage.getFlashMessage();
           // System.out.println("Positive Flash: " + successFlash);
            //if (!successFlash.contains("You logged into a secure area!")) {
             //   throw new AssertionError("Positive login failed: " + successFlash);
           // }
         // Test 1: Positive Login + Logout
            loginPage.open();
            SecureAreaPage securePage = loginPage.submitLogin("tomsmith", "SuperSecretPassword!");
            String successFlash = securePage.getFlashMessage();
            System.out.println("Positive Flash: " + successFlash);
            if (!successFlash.contains("You logged into a secure area!")) {
                throw new AssertionError("Positive login failed: " + successFlash);
            }

            LoginPage backToLogin = securePage.clickLogout();
            String logoutFlash = backToLogin.getFlashMessage();
            System.out.println("Logout Flash: " + logoutFlash);
            if (!logoutFlash.contains("You logged out of the secure area!")) {
                throw new AssertionError("Logout failed: " + logoutFlash);
            }

            // Test 2: Negative Login (Invalid Password)
            driver.manage().deleteAllCookies();
            loginPage.open();
            loginPage.loginAs("tomsmith", "WrongPassword123!");
            System.out.println("URL: " + loginPage.getCurrentUrl());
            String errorFlash = loginPage.getFlashMessage();
            String currentUrl = loginPage.getCurrentUrl();
            System.out.println("Negative Flash: " + errorFlash);
            System.out.println("URL after failed login: " + currentUrl);

            if (!errorFlash.contains("Your password is invalid!") || !currentUrl.endsWith("/login")) {
                throw new AssertionError("Negative login check failed.");
            }

            System.out.println("PASS: Both POM login tests succeeded.");
        } finally {
            driver.quit();
        }
    }

	}


