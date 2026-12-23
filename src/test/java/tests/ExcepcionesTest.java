package tests;

import base.BaseTest;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.Capturas;
import java.time.Duration;

/** Sesión 12: provocamos errores a propósito y los manejamos. */
public class ExcepcionesTest extends BaseTest {

    @Test
    public void noSuchElement() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
        try {
            driver.findElement(By.id("no-existe"));
            Assert.fail("Debió lanzar NoSuchElementException");
        } catch (NoSuchElementException e) {
            System.out.println("Capturada NoSuchElementException");
            Capturas.tomar(driver, "no_such_element");
        }
    }

    @Test
    public void timeout() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(2))
                    .until(ExpectedConditions.visibilityOfElementLocated(By.id("no-existe")));
            Assert.fail("Debió lanzar TimeoutException");
        } catch (TimeoutException e) {
            System.out.println("Capturada TimeoutException");
            Capturas.tomar(driver, "timeout");
        }
    }
}
