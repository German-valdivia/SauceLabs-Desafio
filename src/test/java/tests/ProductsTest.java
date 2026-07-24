package tests;

import com.automation.config.BaseTest;
import com.automation.pages.CartPage;
import com.automation.pages.LoginPage;
import com.automation.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductsTest extends BaseTest {

    @Test( description = "Login exitoso y agregar el primer producto al carrito" )
    public void validarLoginYAgregarProductoAlCarrito() {

        // Iniciar sesión
        LoginPage loginPage = new LoginPage();

        loginPage.iniciarSesion(
                "standard_user",
                "secret_sauce" );

        // Validar pantalla de productos
        ProductsPage productsPage = new ProductsPage();

        Assert.assertTrue(
                productsPage.esPantallaProductosVisible(),
                "No se mostró la pantalla PRODUCTS después del login " );

        // Guardar el nombre del producto que agregaremos
        String nombreProducto =
                productsPage.obtenerNombrePrimerProducto();

        // Agregar el primer producto
        productsPage.agregarPrimerProductoAlCarrito();

        // Abrir el carrito
        productsPage.abrirCarrito();

        // Validar pantalla del carrito
        CartPage cartPage = new CartPage();

        Assert.assertTrue(
                cartPage.esPantallaCarritoVisible(),
                "No se mostró la pantalla YOUR CART");

        // 7. Validar que el producto aparezca
        Assert.assertTrue(
                cartPage.productoEstaEnCarrito(nombreProducto),
                "El producto agregado no aparece en el carrito "
        );

        // 8. Validar que el nombre coincida
        Assert.assertEquals(
                cartPage.obtenerNombreProducto(nombreProducto),
                nombreProducto,
                "El producto del carrito no coincide con el producto agregado."
        );
    }
}
