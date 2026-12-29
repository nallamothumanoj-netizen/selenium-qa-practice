package practice.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class WebTablesPage {
	
	private final WebDriver driver;
    private final WebDriverWait wait;

    private final By addButton = By.id("addNewRecordButton");
    private final By searchBox = By.id("searchBox");

    private final By firstNameInput = By.id("firstName");
    private final By lastNameInput = By.id("lastName");
    private final By emailInput = By.id("userEmail");
    private final By ageInput = By.id("age");
    private final By salaryInput = By.id("salary");
    private final By departmentInput = By.id("department");
    private final By submitButton = By.id("submit");

    private final By registrationModal = By.cssSelector(".modal-content");
    private final By tableRows = By.cssSelector("table tbody tr");

    public WebTablesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(12));
    }

    public void open() {
        driver.get("https://demoqa.com/webtables");
        wait.until(ExpectedConditions.visibilityOfElementLocated(addButton));
    }

    public void clickAdd() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(addButton));
        scrollIntoView(btn);
        btn.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(registrationModal));
    }

    public void fillEmployeeForm(String firstName, String lastName, String email,
                                 String age, String salary, String department) {
        type(firstNameInput, firstName);
        type(lastNameInput, lastName);
        type(emailInput, email);
        type(ageInput, age);
        type(salaryInput, salary);
        type(departmentInput, department);
    }

    public void submitForm() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(submitButton));
        scrollIntoView(btn);
        btn.click();
    }

    public boolean waitForModalToClose() {
        Boolean closed = wait.until(ExpectedConditions.invisibilityOfElementLocated(registrationModal));
        return Boolean.TRUE.equals(closed);
    }

    public boolean isModalDisplayed() {
        List<WebElement> modals = driver.findElements(registrationModal);
        return !modals.isEmpty() && modals.get(0).isDisplayed();
    }

    public void search(String keyword) {
        WebElement box = wait.until(ExpectedConditions.elementToBeClickable(searchBox));
        scrollIntoView(box);
        box.click();
        box.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        box.sendKeys(Keys.BACK_SPACE);
        if (keyword != null && !keyword.isEmpty()) {
            box.sendKeys(keyword);
        }
    }

    public int getNonEmptyRowCount() {
        int count = 0;
        for (WebElement row : driver.findElements(tableRows)) {
            if (!row.getText().trim().isEmpty()) {
                count++;
            }
        }
        return count;
    }

    public boolean isRecordPresent(String text) {
        for (WebElement row : driver.findElements(tableRows)) {
            String rowText = row.getText().trim();
            if (!rowText.isEmpty() && rowText.contains(text)) {
                return true;
            }
        }
        return false;
    }

    public boolean waitForRecordPresent(final String text) {
        Boolean result = wait.until(new ExpectedCondition<Boolean>() {
            @Override
            public Boolean apply(WebDriver input) {
                return isRecordPresent(text);
            }
        });
        return Boolean.TRUE.equals(result);
    }

    public boolean waitForRecordAbsent(final String text) {
        Boolean result = wait.until(new ExpectedCondition<Boolean>() {
            @Override
            public Boolean apply(WebDriver input) {
                return !isRecordPresent(text);
            }
        });
        return Boolean.TRUE.equals(result);
    }

    public boolean waitForRowCount(final int expectedCount) {
        Boolean result = wait.until(new ExpectedCondition<Boolean>() {
            @Override
            public Boolean apply(WebDriver input) {
                return getNonEmptyRowCount() == expectedCount;
            }
        });
        return Boolean.TRUE.equals(result);
    }

    public String getRowDepartment(String email) {
        WebElement row = findRowByText(email);
        if (row == null) {
            return "";
        }
        List<WebElement> cells = row.findElements(By.cssSelector("td"));
        // Columns: 0=First Name, 1=Last Name, 2=Age, 3=Email, 4=Salary, 5=Department, 6=Action
        return cells.size() > 5 ? cells.get(5).getText().trim() : "";
    }

    public void clickEditForRecord(String text) {
        WebElement row = findRowByText(text);
        if (row == null) {
            throw new IllegalStateException("Row not found for editing: " + text);
        }
        WebElement editBtn = row.findElement(By.cssSelector("[title='Edit']"));
        scrollIntoView(editBtn);
        editBtn.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(registrationModal));
    }

    public void clickDeleteForRecord(String text) {
        WebElement row = findRowByText(text);
        if (row == null) {
            throw new IllegalStateException("Row not found for deletion: " + text);
        }
        WebElement deleteBtn = row.findElement(By.cssSelector("[title='Delete']"));
        scrollIntoView(deleteBtn);
        deleteBtn.click();
    }

    private WebElement findRowByText(String text) {
        for (WebElement row : driver.findElements(tableRows)) {
            String rowText = row.getText().trim();
            if (!rowText.isEmpty() && rowText.contains(text)) {
                return row;
            }
        }
        return null;
    }

    private void type(By locator, String value) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        el.click();
        el.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        el.sendKeys(Keys.BACK_SPACE);
        if (value != null && !value.isEmpty()) {
            el.sendKeys(value);
        }
    }

    private void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
    }
}