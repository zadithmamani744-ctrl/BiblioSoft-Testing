package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.DBUtils;

/** Sesión 15: login con credenciales almacenadas en MySQL. Ejecutar con testng-db.xml. */
public class LoginBDTest extends BaseTest {
    @DataProvider(name = "credencialesBD")
    public Object[][] datosDesdeBD() {
        return DBUtils.leerUsuarios();
    }

    @Test(dataProvider = "credencialesBD")
    public void loginConDatosDeMySQL(String usuario, String clave, boolean debeEntrar) {
        LoginPage login = new LoginPage(driver);
        login.login(usuario, clave);
        Assert.assertEquals(login.entroAProductos(), debeEntrar,
                "Resultado inesperado para el usuario: " + usuario);
    }
}
