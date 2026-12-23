package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

/** Sesiones 9, 10 y 13: flujo de compra, orden y carrito. */
public class CompraTest extends BaseTest {

    private ProductosPage entrar() {
        new LoginPage(driver).login("standard_user", "secret_sauce");
        return new ProductosPage(driver);
    }

    @Test(description = "CP05 y CP06")
    public void agregarDosProductos() {
        ProductosPage p = entrar();
        Assert.assertEquals(p.titulo(), "Products");
        p.agregar("add-to-cart-sauce-labs-backpack");
        p.agregar("add-to-cart-sauce-labs-bike-light");
        Assert.assertEquals(p.cantidadCarrito(), "2");
    }

    @Test(description = "CP07")
    public void quitarProducto() {
        ProductosPage p = entrar();
        p.agregar("add-to-cart-sauce-labs-backpack");
        p.quitar("remove-sauce-labs-backpack");
        Assert.assertEquals(p.cantidadCarrito(), "0");
    }

    @Test(description = "CP08")
    public void ordenarPorPrecio() {
        ProductosPage p = entrar();
        p.ordenarPor("Price (low to high)");
        Assert.assertEquals(p.primerPrecio(), 7.99, 0.001);
    }

    @Test(description = "CP09")
    public void checkoutCompleto() {
        ProductosPage p = entrar();
        p.agregar("add-to-cart-sauce-labs-backpack");
        p.irAlCarrito();
        CarritoPage carrito = new CarritoPage(driver);
        Assert.assertEquals(carrito.cantidadItems(), 1);
        carrito.irACheckout();
        CheckoutPage c = new CheckoutPage(driver);
        c.llenarDatos("Ana", "Perez", "21001");
        c.continuar();
        c.finalizar();
        Assert.assertEquals(c.mensajeFinal(), "Thank you for your order!");
    }

    @Test(description = "CP10")
    public void checkoutSinDatos() {
        ProductosPage p = entrar();
        p.agregar("add-to-cart-sauce-labs-backpack");
        p.irAlCarrito();
        new CarritoPage(driver).irACheckout();
        CheckoutPage c = new CheckoutPage(driver);
        c.continuar();
        Assert.assertTrue(c.textoError().contains("First Name is required"));
    }
}
