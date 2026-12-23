package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

/** Crea el navegador solicitado y centraliza su configuración. */
public final class DriverFactory {
    private DriverFactory() { }

    public static WebDriver crear(String navegador) {
        String elegido = navegador == null ? "chrome" : navegador.trim().toLowerCase();

        return switch (elegido) {
            case "chrome" -> {
                WebDriverManager.chromedriver().setup();
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--start-maximized", "--disable-notifications");
                yield new ChromeDriver(options);
            }
            case "firefox" -> {
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions options = new FirefoxOptions();
                yield new FirefoxDriver(options);
            }
            default -> throw new IllegalArgumentException(
                    "Navegador no soportado: " + elegido + ". Usa chrome o firefox.");
        };
    }
}
