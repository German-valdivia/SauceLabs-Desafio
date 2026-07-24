package tests;

import com.automation.config.BaseTest;
import com.automation.pages.CartPage;
import com.automation.pages.CheckoutPage;
import com.automation.pages.LoginPage;
import com.automation.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PurchaseFlowTest extends BaseTest {

    @Test( description = "Validar el flujo completo de compra de un producto" )
    public void validarFlujoCompletoDeCompra() {

        /* Iniciar sesión con un usuario válido */
        LoginPage loginPage = new LoginPage();

        loginPage.iniciarSesion(
                "standard_user",
                "secret_sauce" );

        /* Validar la pantalla de productos */
        ProductsPage productsPage = new ProductsPage();

        Assert.assertTrue(
                productsPage.esPantallaProductosVisible(),
                "No se mostró la pantalla PRODUCTS después del login" );

        /* Guardar el nombre del producto que agregaremos */
        String nombreProducto =
                productsPage.obtenerNombrePrimerProducto();

        /* Agregar el primer producto al carrito */
        productsPage.agregarPrimerProductoAlCarrito();

        /* Abrir el carrito */
        productsPage.abrirCarrito();

        /* Validar la pantalla del carrito */
        CartPage cartPage = new CartPage();

        Assert.assertTrue(
                cartPage.esPantallaCarritoVisible(),
                "No se mostró la pantalla YOUR CART" );

        /* Validar que el producto agregado aparezca */
        Assert.assertTrue(
                cartPage.productoEstaEnCarrito(nombreProducto),
                "El producto agregado no aparece en el carrito " );

        Assert.assertEquals(
                cartPage.obtenerNombreProducto(nombreProducto),
                nombreProducto,
                "El producto del carrito no coincide con el producto agregado" );

        /* Ir al Checkout */
        cartPage.presionarCheckout();

        /* Validar la pantalla de información */
        CheckoutPage checkoutPage = new CheckoutPage();

        Assert.assertTrue(
                checkoutPage.esPantallaInformacionVisible(),
                "No se mostró la pantalla CHECKOUT: INFORMATION."
        );

        /* Completar el formulario con los datos solicitados */
        checkoutPage.completarFormulario(
                "Test",
                "User",
                "12345"
        );

        /* Continuar al resumen de la compra */
        checkoutPage.presionarContinuar();

        /* Validar la pantalla de resumen */
        Assert.assertTrue(
                checkoutPage.esPantallaResumenVisible(),
                "No se mostro la pantalla CHECKOUT: OVERVIEW" );

        /* Validar que el producto aparezca en el resumen de compra*/
        Assert.assertTrue(
                checkoutPage.productoApareceEnResumen(nombreProducto),
                "El producto no aparece en el resumen de la compra " );

        /* Obtener los valores */
        double subtotal =
                checkoutPage.obtenerItemTotal();

        double impuesto =
                checkoutPage.obtenerImpuesto();

        double totalMostrado =
                checkoutPage.obtenerTotalFinal();

        double totalEsperado =
                subtotal + impuesto;

        System.out.println(
                "Producto comprado: " + nombreProducto );

        System.out.println(
                "Subtotal: $" + subtotal );

        System.out.println(
                "Impuesto: $" + impuesto );

        System.out.println(
                "Total esperado: $" + totalEsperado );

        System.out.println(
                "Total mostrado: $" + totalMostrado );

        /* Validar el total - aproximacion de 0.01 para valores decimales */
        Assert.assertEquals(
                totalMostrado,
                totalEsperado,
                0.01,
                "El total de la compra es incorrecto" );

        Assert.assertTrue(
                checkoutPage.totalEsCorrecto(),
                "La suma del subtotal y el impuesto no coincide con el total" );

        /* Finalizar la compra */
        checkoutPage.presionarFinalizar();

        /* Validar la pantalla final */
        Assert.assertTrue(
                checkoutPage.esPantallaCompraCompletaVisible(),
                "No se mostró la pantalla CHECKOUT: COMPLETE" );

        /* Validar el mensaje de confirmación */
        Assert.assertTrue(
                checkoutPage.compraFinalizadaCorrectamente(),
                "No apareció el mensaje de confirmación de la compra " );

        Assert.assertEquals(
                checkoutPage.obtenerMensajeCompraFinalizada(),
                "THANK YOU FOR YOU ORDER",
                "El mensaje final de confirmación no coincide " );
    }
}
