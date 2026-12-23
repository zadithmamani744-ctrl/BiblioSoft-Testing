package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By usuario = By.id("user-name");
    private final By clave = By.id("password");
    private final By boton = By.id("login-button");
    private final By error = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void login(String u, String c) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(usuario)).clear();
        driver.findElement(usuario).sendKeys(u);
        driver.findElement(clave).clear();
        driver.findElement(clave).sendKeys(c);
        wait.until(ExpectedConditions.elementToBeClickable(boton)).click();
    }

    public String textoError() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(error)).getText();
    }

    public boolean hayError() {
        return !driver.findElements(error).isEmpty();
    }

    public boolean entroAProductos() {
        wait.until(d -> d.getCurrentUrl().contains("inventory") || !d.findElements(error).isEmpty());
        return driver.getCurrentUrl().contains("inventory");
    }
}
