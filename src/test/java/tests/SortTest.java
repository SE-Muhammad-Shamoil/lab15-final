package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.InventoryPage;
import pages.LoginPage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class SortTest extends BaseTest {

    @Test
    @DisplayName("TC-07 Sorting by price low to high orders the products")
    void sortByPriceLowToHigh() {
        new LoginPage(driver).loginAs(System.getProperty("app.user", "standard_user"), "secret_sauce");
        InventoryPage inventory = new InventoryPage(driver);
        inventory.sortBy("lohi");
        List<Double> prices = inventory.getPrices();
        List<Double> expected = new ArrayList<>(prices);
        Collections.sort(expected);
        assertEquals(expected, prices);
    }
}
