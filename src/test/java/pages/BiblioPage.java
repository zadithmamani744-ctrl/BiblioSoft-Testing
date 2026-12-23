package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class BiblioPage {
    private final WebDriver driver;
    private final By titulo = By.id("titulo"), autor = By.id("autor"), categoria = By.id("categoria");
    private final By mensaje = By.id("mensaje"), lista = By.id("listaLibros"), buscar = By.id("buscar"), filtro = By.id("filtroCategoria");
    public BiblioPage(WebDriver driver) { this.driver = driver; }
    public void registrar(String t, String a, String c) { driver.findElement(titulo).clear(); driver.findElement(titulo).sendKeys(t); driver.findElement(autor).clear(); driver.findElement(autor).sendKeys(a); new Select(driver.findElement(categoria)).selectByVisibleText(c); driver.findElement(By.id("btnRegistrar")).click(); }
    public void enviarFormularioVacio() { driver.findElement(By.id("btnRegistrar")).click(); }
    public String mensaje() { return driver.findElement(mensaje).getText(); }
    public void buscar(String texto) { driver.findElement(buscar).clear(); driver.findElement(buscar).sendKeys(texto); }
    public void filtrar(String cat) { new Select(driver.findElement(filtro)).selectByVisibleText(cat); }
    public boolean contieneLibro(String texto) { return driver.findElement(lista).getText().contains(texto); }
    public int cantidadLibros() { return driver.findElements(By.cssSelector("#listaLibros .book")).size(); }
    public void eliminarPorTitulo(String texto) {
        var libros = driver.findElements(By.cssSelector("#listaLibros .book"));
        for (var libro : libros) if (libro.getText().contains(texto)) { libro.findElement(By.cssSelector("button[data-delete]")).click(); return; }
        throw new AssertionError("No se encontró el libro para eliminar: " + texto);
    }
    public String total() { return driver.findElement(By.id("totalLibros")).getText(); }
}
