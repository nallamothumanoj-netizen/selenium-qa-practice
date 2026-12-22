package practice.tests;
import org.testng.annotations.*;

public class TestNGLifecycleDemo {
	@BeforeSuite
    public void beforeSuite() {
        System.out.println("1. @BeforeSuite - Setup Extent Report & Config");
    }

    @BeforeTest
    public void beforeTest() {
        System.out.println("2. @BeforeTest - Configure QA Environment");
    }

    @BeforeClass
    public void beforeClass() {
        System.out.println("3. @BeforeClass - Initialize Page Objects");
    }

    @BeforeMethod
    public void beforeMethod() {
        System.out.println("4. @BeforeMethod - Launch Browser & Open App URL");
    }

    @Test
    public void testSearchRecord() {
        System.out.println(" >> @Test 1 - Executing Search Record Test");
    }

    @Test
    public void testUpdateRecord() {
        System.out.println(" >> @Test 2 - Executing Update Record Test");
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("5. @AfterMethod - Close Browser (driver.quit)");
    }

    @AfterClass
    public void afterClass() {
        System.out.println("6. @AfterClass - Clear Class Test Data");
    }

    @AfterTest
    public void afterTest() {
        System.out.println("7. @AfterTest - End QA Module Execution");
    }

    @AfterSuite
    public void afterSuite() {
        System.out.println("8. @AfterSuite - Flush Final HTML Report");
    }
}
	


