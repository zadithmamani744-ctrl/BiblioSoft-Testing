package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class CheckoutPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By nombre = By.id("first-name");
    private final By apellido = By.id("last-name");
    private final By postal = By.id("postal-code");
    private final By continuar = By.id("continue");
    private final By finalizar = By.id("finish");
    private final By mensaje = By.className("complete-header");
    private final By error = By.cssSelector("[data-test='error']");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void llenarDatos(String n, String a, String p) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nombre)).sendKeys(n);
        driver.findElement(apellido).sendKeys(a);
        driver.findElement(postal).sendKeys(p);
    }

    public void continuar() { wait.until(ExpectedConditions.elementToBeClickable(continuar)).click(); }
    public void finalizar() { wait.until(ExpectedConditions.elementToBeClickable(finalizar)).click(); }
    public String mensajeFinal() { return wait.until(ExpectedConditions.visibilityOfElementLocated(mensaje)).getText(); }
    public String textoError() { return wait.until(ExpectedConditions.visibilityOfElementLocated(error)).getText(); }
}
