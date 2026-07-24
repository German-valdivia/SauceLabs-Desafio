package com.automation.pages;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ProductsPage extends BasePage {

    private final By tituloProductos =
            AppiumBy.androidUIAutomator(
                    "new UiSelector().text(\"PRODUCTS\")" );

    private final By botonesAgregarCarrito =
            AppiumBy.accessibilityId("test-ADD TO CART");

    private final By iconoCarrito =
            AppiumBy.accessibilityId("test-Cart");

    private final By botonOrdenamiento =
            AppiumBy.accessibilityId(
                    "test-Modal Selector Button" );

    private final By opcionPrecioMayorAMenor =
            AppiumBy.androidUIAutomator(
                    "new UiSelector().text(\"Price (high to low)\")" );

    private final By nombrePrimerProducto =
            AppiumBy.androidUIAutomator(
                    "new UiSelector().text(\"Sauce Labs Backpack\")" );

    private final By preciosProductos =
            AppiumBy.androidUIAutomator(
                    "new UiSelector().textMatches(\"\\$[0-9]+\\.[0-9]{2}\")" );


    public boolean esPantallaProductosVisible() {
        return isDisplayed(tituloProductos); }

    public String obtenerNombrePrimerProducto() {
        return getText(nombrePrimerProducto); }

    public void agregarPrimerProductoAlCarrito() {

        waitForElementVisible(botonesAgregarCarrito);

        List<WebElement> botones =
                driver.findElements(botonesAgregarCarrito);

        if (botones.isEmpty()) {
            throw new IllegalStateException(
                    "No se encontraron botones ADD TO CART " );
        }

        botones.get(0).click();
    }

    public void abrirCarrito() {
        click(iconoCarrito); }

    public void abrirMenuOrdenamiento() {
        click(botonOrdenamiento);
    }

    public void ordenarPorPrecioMayorAMenor() {
        abrirMenuOrdenamiento();
        click(opcionPrecioMayorAMenor); }

    public double obtenerPrimerPrecio() {

        waitForElementVisible(preciosProductos);

        List<WebElement> precios =
                driver.findElements(preciosProductos);

        if (precios.isEmpty()) {
            throw new IllegalStateException(
                    "No se encontraron precios al inicio de la lista "
            );
        }

        String textoPrimerPrecio =
                precios.get(0).getText();

        return convertirPrecioANumero(textoPrimerPrecio);
    }

    public void desplazarHastaFinalDeProductos() {

        /* Bajar hasta la ultima fila de productos*/

        BasePage.scrollDown(600);
        BasePage.scrollDown(600);
    }

    public double obtenerUltimoPrecio() {

        waitForElementVisible(preciosProductos);

        List<WebElement> precios =
                driver.findElements(preciosProductos);

        if (precios.isEmpty()) {
            throw new IllegalStateException(
                    "No se encontraron precios al final de la lista "
            );
        }

        WebElement ultimoPrecioVisible =
                precios.get(precios.size() - 1);

        return convertirPrecioANumero(
                ultimoPrecioVisible.getText()
        );
    }

    private double convertirPrecioANumero(
            String precioTexto
    ) {

        String precioSinSimbolo =
                precioTexto
                        .replace("$", "")
                        .trim();

        if (precioSinSimbolo.isBlank()) {
            throw new IllegalArgumentException(
                    "No se pudo convertir el precio: "
                            + precioTexto
            );
        }

        return Double.parseDouble(precioSinSimbolo);
    }
}
