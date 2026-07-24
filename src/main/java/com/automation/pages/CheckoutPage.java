package com.automation.pages;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class CheckoutPage extends BasePage {

    // CHECKOUT INFORMATION
    private final By tituloInformacion =
            AppiumBy.androidUIAutomator(
                    "new UiSelector().text(\"CHECKOUT: INFORMATION\")"
            );

    private final By campoNombre =
            AppiumBy.accessibilityId("test-First Name");

    private final By campoApellido =
            AppiumBy.accessibilityId("test-Last Name");

    private final By campoCodigoPostal =
            AppiumBy.accessibilityId("test-Zip/Postal Code");

    private final By botonContinuar =
            AppiumBy.accessibilityId("test-CONTINUE");


    // CHECKOUT OVERVIEW
    private final By tituloResumen =
            AppiumBy.androidUIAutomator(
                    "new UiSelector().text(\"CHECKOUT: OVERVIEW\")");

    private final By itemTotal =
            AppiumBy.androidUIAutomator(
                    "new UiSelector().textStartsWith(\"Item total:\")");

    private final By impuesto =
            AppiumBy.androidUIAutomator(
                    "new UiSelector().textStartsWith(\"Tax:\")");

    private final By totalFinal =
            AppiumBy.androidUIAutomator(
                    "new UiSelector().textStartsWith(\"Total:\")");

    private final By botonFinalizar =
            AppiumBy.accessibilityId("test-FINISH");


    // CHECKOUT COMPLETE
    private final By tituloCompraCompleta =
            AppiumBy.androidUIAutomator(
                    "new UiSelector().text(\"CHECKOUT: COMPLETE!\")");

    private final By mensajeCompraFinalizada =
            AppiumBy.androidUIAutomator(
                    "new UiSelector().text(\"THANK YOU FOR YOU ORDER\")");


    // Métodos del formulario

    public boolean esPantallaInformacionVisible() {
        return isDisplayed(tituloInformacion); }

    public void ingresarNombre(String nombre) {
        type(campoNombre, nombre); }

    public void ingresarApellido(String apellido) {
        type(campoApellido, apellido); }

    public void ingresarCodigoPostal(String codigoPostal) {
        type(campoCodigoPostal, codigoPostal); }

    public void completarFormulario(
            String nombre,
            String apellido,
            String codigoPostal
    ) {
        ingresarNombre(nombre);
        ingresarApellido(apellido);
        ingresarCodigoPostal(codigoPostal);
    }

    public void presionarContinuar() {
        click(botonContinuar); }


    // Métodos del resumen de compra

    public boolean esPantallaResumenVisible() {
        return isDisplayed(tituloResumen); }

    public boolean productoApareceEnResumen(String nombreProducto) {
        return isDisplayed(
                crearLocalizadorProducto(nombreProducto)
        );
    }

    public double obtenerItemTotal() {
        String textoItemTotal = getText(itemTotal);

        return convertirMonto(textoItemTotal); }

    public double obtenerImpuesto() {
        String textoImpuesto = getText(impuesto);

        return convertirMonto(textoImpuesto); }

    public double obtenerTotalFinal() {
        String textoTotal = getText(totalFinal);

        return convertirMonto(textoTotal); }

    public boolean totalEsCorrecto() {

        double subtotal = obtenerItemTotal();
        double tax = obtenerImpuesto();
        double totalMostrado = obtenerTotalFinal();

        double totalEsperado = subtotal + tax;

        /* margen de error 0.01 para comparacion de decimales */
        return Math.abs(totalEsperado - totalMostrado) < 0.01;
    }

    public void presionarFinalizar() {

        /* baja hasta el final de la pantalla para encontrar y presionar el botón FINISH.*/
        BasePage.scrollDown(700);

        click(botonFinalizar); }


    // Métodos de confirmación de compra

    public boolean esPantallaCompraCompletaVisible() {
        return isDisplayed(tituloCompraCompleta); }

    public boolean compraFinalizadaCorrectamente() {
        return isDisplayed(mensajeCompraFinalizada); }

    public String obtenerMensajeCompraFinalizada() {
        return getText(mensajeCompraFinalizada); }


    // Métodos de crear localizador y convertir monto

    private By crearLocalizadorProducto(String nombreProducto) {

        return AppiumBy.androidUIAutomator(
                "new UiSelector().text(\""
                        + nombreProducto
                        + "\")" );
    }

    private double convertirMonto(String texto) {

        /* Total: $32.39 -> 32.39 */

        String valorNumerico =
                texto.replaceAll("[^0-9.]", "");

        if (valorNumerico.isBlank()) {
            throw new IllegalArgumentException(
                    "No se pudo obtener un monto desde el texto: "
                            + texto );
        }

        return Double.parseDouble(valorNumerico);
    }
}
