package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.*;

import utils.Capturas;

import java.time.Duration;

/**
 * Configuración común de Selenium.
 * Abre SauceDemo antes de cada prueba y guarda evidencia antes de cerrar el navegador.
 */
public abstract class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;

    protected static final String URL = "https://www.saucedemo.com";

    @Parameters("navegador")
    @BeforeMethod(alwaysRun = true)
    public void abrir(@Optional("chrome") String navegador) {
        driver = DriverFactory.crear(navegador);
        driver.manage().window().maximize();

        // Se usan esperas explícitas en los Page Objects.
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get(URL);
    }

    /**
     * Se ejecuta después de cada @Test.
     * La captura se toma ANTES de driver.quit(), cuando el navegador sigue abierto.
     */
    @AfterMethod(alwaysRun = true)
    public void cerrar(ITestResult resultado) {
        try {
            if (driver != null) {
                String estado;

                if (resultado.isSuccess()) {
                    estado = "APROBADA";
                } else if (resultado.getStatus() == ITestResult.SKIP) {
                    estado = "OMITIDA";
                } else {
                    estado = "FALLIDA";
                }

                String nombrePrueba = resultado.getTestClass().getRealClass().getSimpleName()
                        + "_" + resultado.getMethod().getMethodName();

                // Guarda evidencia tanto si la prueba pasa como si falla.
                Capturas.tomar(driver, nombrePrueba, estado);
            }
        } finally {
            if (driver != null) {
                driver.quit();
                driver = null;
                wait = null;
            }
        }
    }
}
