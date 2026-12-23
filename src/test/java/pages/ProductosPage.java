package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.List;

public class ProductosPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By titulo = By.className("title");
    private final By badge = By.className("shopping_cart_badge");
    private final By carrito = By.className("shopping_cart_link");
    private final By orden = By.className("product_sort_container");
    private final By precios = By.className("inventory_item_price");

    public ProductosPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String titulo() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(titulo)).getText();
    }

    public void agregar(String idBoton) {
        wait.until(ExpectedConditions.elementToBeClickable(By.id(idBoton))).click();
    }

    public void quitar(String idBoton) {
        wait.until(ExpectedConditions.elementToBeClickable(By.id(idBoton))).click();
    }

    public String cantidadCarrito() {
        List<WebElement> b = driver.findElements(badge);
        return b.isEmpty() ? "0" : b.get(0).getText();
    }

    public void ordenarPor(String texto) {
        new Select(wait.until(ExpectedConditions.elementToBeClickable(orden))).selectByVisibleText(texto);
    }

    public double primerPrecio() {
        String texto = wait.until(ExpectedConditions.visibilityOfElementLocated(precios))
                .getText().replace("$", "").trim();
        return Double.parseDouble(texto);
    }

    public void irAlCarrito() {
        wait.until(ExpectedConditions.elementToBeClickable(carrito)).click();
    }
}
