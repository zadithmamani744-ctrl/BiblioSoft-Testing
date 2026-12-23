package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Guarda evidencias de Selenium dentro del proyecto.
 * Ruta: evidencias/capturas/
 */
public final class Capturas {

    private static final Path CARPETA = Path.of("evidencias", "capturas");
    private static final DateTimeFormatter FORMATO =
            DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss-SSS");

    private Capturas() {
        // Clase de utilidad: no necesita instancias.
    }

    /**
     * Guarda una captura con el nombre indicado y la fecha/hora actual.
     * Ejemplo: LoginTest_loginDatosFijos_APROBADA_2026-12-23_09-40-12-123.png
     */
    public static void tomar(WebDriver driver, String nombre, String estado) {
        if (driver == null) {
            System.out.println("[CAPTURA] No se guardó '" + nombre + "': el navegador es null.");
            return;
        }

        try {
            Files.createDirectories(CARPETA);

            String nombreSeguro = nombre.replaceAll("[^a-zA-Z0-9._-]", "_");
            String estadoSeguro = estado.replaceAll("[^a-zA-Z0-9._-]", "_");
            String fecha = LocalDateTime.now().format(FORMATO);

            File archivoTemporal = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            Path destino = CARPETA.resolve(
                    nombreSeguro + "_" + estadoSeguro + "_" + fecha + ".png"
            );

            Files.copy(archivoTemporal.toPath(), destino);

            System.out.println("[CAPTURA] Evidencia guardada en: "
                    + destino.toAbsolutePath());

        } catch (IOException | WebDriverException e) {
            System.err.println("[CAPTURA] No se pudo guardar '" + nombre
                    + "': " + e.getMessage());
        }
    }

    /** Mantiene compatibilidad con llamadas manuales de las pruebas existentes. */
    public static void tomar(WebDriver driver, String nombre) {
        tomar(driver, nombre, "MANUAL");
    }
}
