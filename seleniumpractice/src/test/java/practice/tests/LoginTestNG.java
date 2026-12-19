package practice.tests;
import org.testng.Assert;
import org.testng.annotations.Test;
import practice.pages.LoginPage;
import practice.pages.SecureAreaPage;

public class LoginTestNG extends BaseTest {
	@Test
    public void positiveLoginAndLogoutTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();

        SecureAreaPage securePage = loginPage.submitLogin("tomsmith", "SuperSecretPassword!");
        Assert.assertTrue(securePage.getFlashMessage().contains("You logged into a secure area!"));

        LoginPage backToLogin = securePage.clickLogout();
        Assert.assertTrue(backToLogin.getFlashMessage().contains("You logged out of the secure area!"));
    }

    @Test
    public void negativePasswordLoginTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.loginAs("tomsmith", "WrongPassword123!");

        Assert.assertTrue(loginPage.getFlashMessage().contains("Your password is invalid!"));
        Assert.assertTrue(loginPage.getCurrentUrl().endsWith("/login"));
    }
}


