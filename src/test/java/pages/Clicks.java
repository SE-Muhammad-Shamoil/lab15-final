package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

// On a slow machine (like the CI runner) a click can come before the page is ready
// and nothing happens. This clicks, checks the result, and clicks again until the
// expected result is there. If it never comes, the test's own check reports it.
public final class Clicks {
    private Clicks() { }

    public static void clickUntil(WebDriver driver, By target, ExpectedCondition<?> done) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10)).until(d -> {
                List<WebElement> found = d.findElements(target);
                if (!found.isEmpty() && found.get(0).isDisplayed() && found.get(0).isEnabled()) {
                    found.get(0).click();
                }
                Object result = done.apply(d);
                return result != null && !Boolean.FALSE.equals(result);
            });
        } catch (TimeoutException e) {
            // leave it to the assertion in the test
        }
    }
}
