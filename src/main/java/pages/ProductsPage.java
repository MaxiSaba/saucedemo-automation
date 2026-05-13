package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By inventoryContainer = By.id("inventory_container");
    private final By cartBadge          = By.cssSelector(".shopping_cart_badge");
    private final By cartLink           = By.cssSelector(".shopping_cart_link");
    private final By pageTitle          = By.cssSelector(".title");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isLoaded() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(inventoryContainer));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String getPageTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
    }

    public void addProductToCartByName(String productName) {
        // saucedemo expone data-test="add-to-cart-sauce-labs-backpack" en cada boton
        String dataTestId = "add-to-cart-" + productName.toLowerCase().replace(" ", "-");
        By addButton = By.cssSelector("[data-test='" + dataTestId + "']");
        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
    }

    public int getCartItemCount() {
        try {
            return Integer.parseInt(driver.findElement(cartBadge).getText());
        } catch (Exception e) {
            return 0;
        }
    }

    public void goToCart() {
        driver.findElement(cartLink).click();
    }
}
