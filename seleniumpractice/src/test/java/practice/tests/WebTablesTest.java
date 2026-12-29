package practice.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import practice.pages.WebTablesPage;


@Listeners(TestListener.class)
public class WebTablesTest extends BaseTest {
	private WebTablesPage openWebTablesPage() {
        WebTablesPage page = new WebTablesPage(driver); // or getDriver() if BaseTest uses a getter
        page.open();
        return page;
    }

	@DataProvider(name = "employeeData")
	public Object[][] getEmployeeData() {
	    long ts = System.currentTimeMillis();
	    return new Object[][] {
	        { "John", "Doe", "john." + ts + "@test.com", "28", "50000", "QA" },
	        { "Priya", "Sharma", "priya." + ts + "@test.com", "31", "65000", "Automation" }
	    };
	}

	@Test(priority = 1, dataProvider = "employeeData", groups = {"smoke", "regression"})
	public void tcWt01_addValidEmployeeRecord(String firstName, String lastName, String email,
	                                          String age, String salary, String department) {
	    WebTablesPage webTablesPage = openWebTablesPage();

	    webTablesPage.clickAdd();
	    webTablesPage.fillEmployeeForm(firstName, lastName, email, age, salary, department);
	    webTablesPage.submitForm();

	    Assert.assertTrue(webTablesPage.waitForModalToClose(), "Modal should close after valid submit.");
	    webTablesPage.search(email);
	    Assert.assertTrue(webTablesPage.waitForRecordPresent(email), "New employee record should appear in table.");
	}
	
    @Test(priority = 2, groups = {"regression"})
    public void tcWt02_validateMandatoryAndInvalidEmail() {
        WebTablesPage webTablesPage = openWebTablesPage();

        webTablesPage.clickAdd();
        webTablesPage.fillEmployeeForm("", "Doe", "john@", "28", "50000", "QA");
        webTablesPage.submitForm();

        Assert.assertTrue(webTablesPage.isModalDisplayed(), "Modal should remain open on invalid input.");
        Assert.assertFalse(webTablesPage.isRecordPresent("john@"), "Invalid record should not be added.");
    }

    @Test(priority = 3, groups = {"smoke", "regression"})
    public void tcWt03_searchExistingRecord() {
        WebTablesPage webTablesPage = openWebTablesPage();

        webTablesPage.search("Cierra");

        Assert.assertTrue(webTablesPage.waitForRecordPresent("Cierra"), "Filtered results should contain Cierra.");
        Assert.assertTrue(webTablesPage.waitForRowCount(1), "Only 1 matching row should display.");
    }

    @Test(priority = 4, groups = {"regression"})
    public void tcWt04_editExistingEmployeeDepartment() {
        WebTablesPage webTablesPage = openWebTablesPage();

        webTablesPage.clickEditForRecord("alden@example.com");
        webTablesPage.fillEmployeeForm("Alden", "Cantrell", "alden@example.com", "45", "12000", "Automation");
        webTablesPage.submitForm();

        Assert.assertTrue(webTablesPage.waitForModalToClose(), "Modal should close after editing.");
        Assert.assertEquals(webTablesPage.getRowDepartment("alden@example.com"), "Automation");
    }

    @Test(priority = 5, groups = {"regression"})
    public void tcWt05_deleteExistingEmployeeRecord() {
        WebTablesPage webTablesPage = openWebTablesPage();

        int beforeCount = webTablesPage.getNonEmptyRowCount();
        webTablesPage.clickDeleteForRecord("kierra@example.com");

        Assert.assertTrue(webTablesPage.waitForRecordAbsent("kierra@example.com"), "Deleted row should be removed.");
        Assert.assertTrue(webTablesPage.waitForRowCount(beforeCount - 1), "Row count should decrease by 1.");
    }
}

	
	