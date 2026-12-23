package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.*;
import utils.Capturas;
import java.time.Duration;

public abstract class BiblioBaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected static final String BIBLIO_URL = System.getProperty("biblio.url",
            System.getenv().getOrDefault("BIBLIO_URL", "http://localhost/bibliosoft/web/index.html"));

    @Parameters("navegador")
    @BeforeMethod(alwaysRun = true)
    public void abrir(@Optional("chrome") String navegador) {
        driver = DriverFactory.crear(navegador);
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(12));
        driver.get(BIBLIO_URL);
        wait.until(d -> d.getTitle().contains("BiblioSoft"));
        wait.until(d -> !d.findElement(org.openqa.selenium.By.id("estadoConexion")).getText().contains("Conectando"));
    }

    @AfterMethod(alwaysRun = true)
    public void cerrar(ITestResult resultado) {
        try {
            if (driver != null) {
                String estado = resultado.isSuccess() ? "APROBADA" : (resultado.getStatus() == ITestResult.SKIP ? "OMITIDA" : "FALLIDA");
                Capturas.tomar(driver, getClass().getSimpleName() + "_" + resultado.getMethod().getMethodName(), estado);
            }
        } finally { if (driver != null) { driver.quit(); driver = null; wait = null; } }
    }
}
