package practice.tests;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AssertionComparisonTest {
	@Test(priority = 1)
    public void hardAssertExample() {
        System.out.println("Hard Assert Check 1: Page Title");
        Assert.assertEquals("Dashboard", "Dashboard");
        System.out.println("Hard Assert Check 2: Record Count");
        Assert.assertEquals(10, 12, "Record count mismatch!");
        System.out.println("Hard Assert Check 3: Footer Text");
    }

    @Test(priority = 2)
    public void softAssertExample() {
        SoftAssert softAssert = new SoftAssert();
        System.out.println("Soft Assert Check 1: Page Title");
        softAssert.assertEquals("Dashboard", "Dashboard");
        System.out.println("Soft Assert Check 2: Record Count");
        softAssert.assertEquals(10, 12, "Record count mismatch!");
        System.out.println("Soft Assert Check 3: Footer Text");
        softAssert.assertEquals("v2.4", "v2.5", "Version mismatch!");
        softAssert.assertAll();
    }
}


