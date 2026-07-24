package com.automation.pages;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class CartPage extends BasePage {

    private final By tituloCarrito =
            AppiumBy.androidUIAutomator(
                    "new UiSelector().text(\"YOUR CART\")"
            );

    private final By botonCheckout =
            AppiumBy.accessibilityId("test-CHECKOUT");

    public boolean esPantallaCarritoVisible() {
        return isDisplayed(tituloCarrito);
    }

    public boolean productoEstaEnCarrito(String nombreProducto) {
        return isDisplayed(crearLocalizadorProducto(nombreProducto));
    }

    public String obtenerNombreProducto(String nombreProducto) {
        return getText(crearLocalizadorProducto(nombreProducto));
    }

    public void presionarCheckout() {
        click(botonCheckout);
    }

    private By crearLocalizadorProducto(String nombreProducto) {

        return AppiumBy.androidUIAutomator(
                "new UiSelector().text(\""
                        + nombreProducto
                        + "\")"
        );
    }
}
