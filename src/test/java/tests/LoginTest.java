package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pages.InventoryPage;
import pages.LoginPage;
import static org.junit.jupiter.api.Assertions.*;

public class LoginTest extends BaseTest {

    @Test
    @Tag("smoke")
    @DisplayName("TC-01 Valid login opens the Products page")
    void validLoginOpensProducts() {
        new LoginPage(driver).loginAs(System.getProperty("app.user", "standard_user"), "secret_sauce");
        InventoryPage inventory = new InventoryPage(driver);
        assertEquals("Product List", inventory.getTitle());
    }

    @ParameterizedTest(name = "TC-02 wrong password: {0} / {1}")
    @CsvSource({
        "standard_user, wrong_pass",
        "standard_user, Secret_sauce",
        "standard_user, secret_sauce1",
        "unknown_user, secret_sauce"
    })
    void wrongPasswordIsRejected(String user, String pass) {
        LoginPage login = new LoginPage(driver);
        login.loginAs(user, pass);
        assertTrue(login.getErrorMessage().contains("do not match"));
        assertEquals(BASE_URL, driver.getCurrentUrl());
    }
}
