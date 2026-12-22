package practice.tests;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestAttributesDemo {

	@Test(priority = 1, groups = {"smoke", "regression"}, description = "Verify valid login")
    public void loginTest() {
        System.out.println("Step 1: Login successful.");
        Assert.assertTrue(true);
    }

    @Test(priority = 2, dependsOnMethods = {"loginTest"}, groups = {"regression"})
    public void createBusinessRecord() {
        System.out.println("Step 2: Creating record...");
        Assert.fail("Database timeout while saving record!");
    }

    @Test(priority = 3, dependsOnMethods = {"createBusinessRecord"}, groups = {"regression"})
    public void verifyRecordInTable() {
        System.out.println("Step 3: Verifying record in table.");
    }

    @Test(priority = 4, enabled = false)
    public void legacyReportExport() {
        System.out.println("Step 4: Exporting legacy report.");
    }

    @Test(priority = 5, invocationCount = 3, timeOut = 2000)
    public void healthCheckPing() {
        System.out.println("Step 5: API Health Check Ping executed.");
    }
}

