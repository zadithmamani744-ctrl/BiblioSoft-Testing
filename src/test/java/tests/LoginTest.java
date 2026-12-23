package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.LoginPage;
import utils.DBUtils;

/** Sesiones 8, 9, 13 y 14: login con datos de prueba definidos en el DataProvider. */
public class LoginTest extends BaseTest {

    @DataProvider(name = "credencialesFijas")
    public Object[][] datosFijos() {
        return new Object[][]{
                {"standard_user", "secret_sauce", true},
                {"locked_out_user", "secret_sauce", false},
                {"standard_user", "clave_mala", false}
        };
    }

    @Test(dataProvider = "credencialesFijas", description = "CP01-CP03 con datos en el código")
    public void loginDatosFijos(String u, String c, boolean debeEntrar) {
        LoginPage login = new LoginPage(driver);
        login.login(u, c);
        Assert.assertEquals(login.entroAProductos(), debeEntrar);
    }

    @Test(description = "CP04 campos vacíos")
    public void loginVacio() {
        LoginPage login = new LoginPage(driver);
        login.login("", "");
        Assert.assertTrue(login.textoError().contains("Username is required"));
    }
}
