package practice.pages;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductsPage {
	private final WebDriver driver;
    private final WebDriverWait wait;

    private final By firstProductAddToCart = By.cssSelector(".features_items .product-image-wrapper:first-child a.add-to-cart");
    private final By viewCartLink = By.cssSelector("#cartModal a[href='/view_cart']");
    private final By searchInput = By.id("search_product");
    private final By searchButton = By.id("submit_search");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openProductsPage() {
        driver.get("https://automationexercise.com/products");
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
    }

    public void searchProduct(String productName) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
        input.clear();
        input.sendKeys(productName);
        driver.findElement(searchButton).click();
    }

    public void addFirstProductToCart() {
        WebElement addBtn = wait.until(ExpectedConditions.elementToBeClickable(firstProductAddToCart));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", addBtn);
        addBtn.click();
    }

    public CartCheckoutPage clickViewCart() {
        WebElement viewCart = wait.until(ExpectedConditions.elementToBeClickable(viewCartLink));
        viewCart.click();
        return new CartCheckoutPage(driver);
    }
}


