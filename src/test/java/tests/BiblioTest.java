package tests;

import base.BiblioBaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.BiblioPage;

public class BiblioTest extends BiblioBaseTest {
    private static final String TITULO_PRUEBA = "Prueba Selenium " + System.currentTimeMillis();
    @Test public void conexionConBaseDeDatos() {
        Assert.assertTrue(driver.findElement(By.id("estadoConexion")).getText().contains("Conectado a MySQL"), "La página debe conectarse con MySQL");
    }
    @Test public void listarLibrosIniciales() {
        BiblioPage p = new BiblioPage(driver);
        wait.until(d -> p.cantidadLibros() >= 3);
        Assert.assertTrue(p.contieneLibro("El principito"));
        Assert.assertTrue(p.contieneLibro("Cien años de soledad"));
    }
    @Test public void registrarLibroEnMySQL() {
        BiblioPage p = new BiblioPage(driver);
        p.registrar(TITULO_PRUEBA, "Yessmi Mamani", "Tecnología");
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("mensaje"), "registrado correctamente"));
        wait.until(d -> p.contieneLibro(TITULO_PRUEBA));
        Assert.assertTrue(p.contieneLibro(TITULO_PRUEBA));
    }
    @Test public void validarFormularioVacio() {
        BiblioPage p = new BiblioPage(driver); int antes = p.cantidadLibros();
        p.enviarFormularioVacio();
        Assert.assertTrue(p.mensaje().contains("Completa todos los campos"));
        Assert.assertEquals(p.cantidadLibros(), antes);
    }
    @Test public void buscarLibroPorTitulo() {
        BiblioPage p = new BiblioPage(driver); p.buscar("principito");
        Assert.assertTrue(p.contieneLibro("El principito"));
        Assert.assertEquals(p.cantidadLibros(), 1);
    }
    @Test public void filtrarPorCategoria() {
        BiblioPage p = new BiblioPage(driver); p.filtrar("Ciencia");
        Assert.assertTrue(p.contieneLibro("Breve historia del tiempo"));
        Assert.assertEquals(p.cantidadLibros(), 1);
    }
    @Test(dependsOnMethods = "registrarLibroEnMySQL") public void eliminarLibroDeMySQL() {
        BiblioPage p = new BiblioPage(driver); p.eliminarPorTitulo(TITULO_PRUEBA);
        wait.until(d -> !p.contieneLibro(TITULO_PRUEBA));
        Assert.assertFalse(p.contieneLibro(TITULO_PRUEBA));
    }
}
