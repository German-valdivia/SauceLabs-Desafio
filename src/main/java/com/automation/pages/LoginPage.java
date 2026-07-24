package com.automation.pages;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private final By campoUsuario =
            AppiumBy.accessibilityId("test-Username");

    private final By campoPassword =
            AppiumBy.accessibilityId("test-Password");

    private final By botonLogin =
            AppiumBy.accessibilityId("test-LOGIN");

    private final By mensajeUsuarioBloqueado =
            AppiumBy.androidUIAutomator(
                    "new UiSelector().text(\"Sorry, this user has been locked out.\")" );

    public void ingresarUsuario(String usuario) {
        type(campoUsuario, usuario);
    }

    public void ingresarPassword(String password) {
        type(campoPassword, password);
    }

    public void presionarLogin() {
        click(botonLogin);
    }

    public void iniciarSesion(
            String usuario,
            String password
    ) {
        ingresarUsuario(usuario);
        ingresarPassword(password);
        presionarLogin();
    }

    public boolean mensajeErrorEsVisible() {
        return isDisplayed(mensajeUsuarioBloqueado); }

    public String obtenerMensajeError() {
        return getText(mensajeUsuarioBloqueado); }


}
