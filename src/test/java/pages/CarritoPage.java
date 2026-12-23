package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class CarritoPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By checkout = By.id("checkout");
    private final By items = By.className("cart_item");

    public CarritoPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public int cantidadItems() { return driver.findElements(items).size(); }

    public void irACheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(checkout)).click();
    }
}
