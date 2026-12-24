package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pages.InventoryPage;
import pages.LoginPage;
import static org.junit.jupiter.api.Assertions.*;

public class CartTest extends BaseTest {
    private static final String PRODUCT = "sauce-labs-backpack";

    @Test
    @Tag("smoke")
    @DisplayName("TC-03 Adding a product shows 1 on the cart badge")
    void addProductShowsBadge() {
        new LoginPage(driver).loginAs(System.getProperty("app.user", "standard_user"), "secret_sauce");
        InventoryPage inventory = new InventoryPage(driver);
        inventory.addToCart(PRODUCT);
        assertEquals("1", inventory.getCartCount());
    }

    @Test
    @DisplayName("TC-04 Removing the product removes the cart badge")
    void removeProductRemovesBadge() {
        new LoginPage(driver).loginAs(System.getProperty("app.user", "standard_user"), "secret_sauce");
        InventoryPage inventory = new InventoryPage(driver);
        inventory.addToCart(PRODUCT);
        inventory.removeFromCart(PRODUCT);
        assertFalse(inventory.isCartBadgeShown());
    }
}
