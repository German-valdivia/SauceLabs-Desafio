package com.automation.pages;

import com.automation.driver.DriverContext;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BasePage {

    protected AndroidDriver driver;
    protected WebDriverWait wait;

    public BasePage() {
        this.driver = DriverContext.getDriver();

        if (this.driver == null) {
            throw new IllegalStateException("El driver no está inicializado.");
        }

        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected WebElement waitForElementVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitForElementClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void click(By locator) {
        waitForElementClickable(locator).click();
    }

    protected void type(By locator, String text) {
        WebElement element = waitForElementVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By locator) {
        return waitForElementVisible(locator).getText();
    }

    protected boolean isDisplayed(By locator) {
        try {
            return waitForElementVisible(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public static void scrollDown(int pixels) {

        try {

            AppiumDriver driver = DriverContext.getDriver();

            Dimension size = driver.manage().window().getSize();

            int startX = size.width / 2;

            int startY;

            if (driver instanceof io.appium.java_client.android.AndroidDriver) {
                startY = (int) (size.height * 0.8);
            } else if (driver instanceof io.appium.java_client.ios.IOSDriver) {
                startY = (int) (size.height * 0.4);
            } else {
                System.out.println("Driver no soportado.");
                return;
            }

            int endY = startY - pixels;

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

            Sequence swipe = new Sequence(finger, 1);

            swipe.addAction(finger.createPointerMove(
                    Duration.ZERO,
                    PointerInput.Origin.viewport(),
                    startX,
                    startY));

            swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

            swipe.addAction(finger.createPointerMove(
                    Duration.ofMillis(600),
                    PointerInput.Origin.viewport(),
                    startX,
                    endY));

            swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

            driver.perform(List.of(swipe));

        } catch (Exception e) {
            System.out.println("Error al hacer scroll hacia abajo: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void esperar(int segundos) {
        System.out.println("Se pausa la ejecucion por " + segundos + " segundos.");
        long sec = segundos * 1000;
        try {
            Thread.sleep(sec);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Fin espera de: " + segundos + " segundos");
    }

}