package tests;

import base.BaseTest;
import org.openqa.selenium.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import static org.openqa.selenium.support.locators.RelativeLocator.with;

/** Sesiones 8 y 10: localizadores tradicionales y relativos. */
public class LocalizadoresTest extends BaseTest {

    @Test
    public void localizadoresTradicionales() {
        Assert.assertTrue(driver.findElement(By.id("user-name")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.name("password")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.className("submit-button")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("#login-button")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//input[@data-test='login-button']")).isDisplayed());
    }

    @Test
    public void localizadoresRelativos() {
        WebElement clave = driver.findElement(By.id("password"));
        WebElement usuarioArriba = driver.findElement(with(By.tagName("input")).above(clave));
        Assert.assertEquals(usuarioArriba.getAttribute("id"), "user-name");

        WebElement usuario = driver.findElement(By.id("user-name"));
        WebElement claveAbajo = driver.findElement(with(By.tagName("input")).below(usuario));
        Assert.assertEquals(claveAbajo.getAttribute("id"), "password");
    }
}
