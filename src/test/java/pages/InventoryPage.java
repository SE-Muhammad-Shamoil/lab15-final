package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class InventoryPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By title = By.className("title");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By cartLink = By.className("shopping_cart_link");
    private final By sortDropdown = By.className("product_sort_container");
    private final By itemPrice = By.className("inventory_item_price");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(title)).getText();
    }

    public void addToCart(String productId) {
        wait.until(ExpectedConditions.elementToBeClickable(By.id("add-to-cart-" + productId)));
        Clicks.clickUntil(driver, By.id("add-to-cart-" + productId),
            ExpectedConditions.presenceOfElementLocated(By.id("remove-" + productId)));
    }

    public void removeFromCart(String productId) {
        wait.until(ExpectedConditions.elementToBeClickable(By.id("remove-" + productId)));
        Clicks.clickUntil(driver, By.id("remove-" + productId),
            ExpectedConditions.presenceOfElementLocated(By.id("add-to-cart-" + productId)));
    }

    public String getCartCount() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge)).getText();
    }

    public boolean isCartBadgeShown() {
        return !driver.findElements(cartBadge).isEmpty();
    }

    public void openCart() {
        Clicks.clickUntil(driver, cartLink, ExpectedConditions.urlContains("cart.html"));
    }

    // Selects a sort option by its value, for example "lohi" (price low to high).
    public void sortBy(String value) {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(sortDropdown));
        new Select(dropdown).selectByValue(value);
    }

    // Returns the price of every product on the page as a number (the $ sign is removed).
    public List<Double> getPrices() {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(itemPrice));
        List<Double> prices = new ArrayList<>();
        for (WebElement element : driver.findElements(itemPrice)) {
            prices.add(Double.parseDouble(element.getText().replace("$", "")));
        }
        return prices;
    }
}
