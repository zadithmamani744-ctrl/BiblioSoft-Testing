package tests;

import base.BaseTest;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import java.time.Duration;

/** Sesión 11: los tres tipos de espera. La implícita ya está en BaseTest. */
public class EsperasTest extends BaseTest {

    @Test
    public void esperaExplicita() {
        WebDriverWait espera = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement boton = espera.until(ExpectedConditions.elementToBeClickable(By.id("login-button")));
        Assert.assertTrue(boton.isDisplayed());
    }

    @Test
    public void esperaFluida() {
        new LoginPage(driver).login("standard_user", "secret_sauce");
        Wait<WebDriver> fluida = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(15))
                .pollingEvery(Duration.ofMillis(500))
                .ignoring(NoSuchElementException.class);
        WebElement titulo = fluida.until(d -> d.findElement(By.className("title")));
        Assert.assertEquals(titulo.getText(), "Products");
    }
}
