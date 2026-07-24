package tests;

import com.automation.config.BaseTest;
import com.automation.pages.LoginPage;
import com.automation.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OrderPriceTest extends BaseTest {

    @Test( description = "Validar ordenamiento de productos por precio de mayor a menor" )
    public void validarOrdenamientoPrecioMayorAMenor() {

        // Iniciar sesión correctamente
        LoginPage loginPage = new LoginPage();

        loginPage.iniciarSesion(
                "standard_user",
                "secret_sauce"
        );

        // Crear la página de productos
        ProductsPage productsPage = new ProductsPage();

        // Validar que se muestre la pantalla PRODUCTS
        Assert.assertTrue(
                productsPage.esPantallaProductosVisible(),
                "No se mostró la pantalla PRODUCTS después del login " );

        // Ordenar los productos desde el precio más alto al mas bajo
        productsPage.ordenarPorPrecioMayorAMenor();

        // Obtener el precio del primer producto
        double primerPrecio =
                productsPage.obtenerPrimerPrecio();

        //  Desplazarse hasta el final de la lista
        productsPage.desplazarHastaFinalDeProductos();

        // Obtener el precio del último producto
        double ultimoPrecio =
                productsPage.obtenerUltimoPrecio();

        // Mostrar los valores obtenidos en la consola
        System.out.println(
                "Primer precio despues de ordenar: $" + primerPrecio );

        System.out.println(
                "Último precio despues de ordenar: $" + ultimoPrecio );

        // Validar que el primer precio sea mayor que el último
        Assert.assertTrue(
                primerPrecio > ultimoPrecio,
                "El ordenamiento por precio es incorrecto "
                        + "Primer precio: $" + primerPrecio
                        + " | Último precio: $" + ultimoPrecio
        );
    }
}


