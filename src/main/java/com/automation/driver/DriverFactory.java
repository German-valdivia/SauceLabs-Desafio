package com.automation.driver;

import com.automation.config.CapabilitiesManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;

public final class DriverFactory {

    private static final String APPIUM_SERVER_URL =
            "http://127.0.0.1:4723";

    private DriverFactory() {
        // Evita que esta clase sea creada con new DriverFactory()
    }

    public static AndroidDriver createAndroidDriver()
            throws MalformedURLException {

        UiAutomator2Options options =
                CapabilitiesManager.getAndroidOptions();

        return new AndroidDriver(
                new URL(APPIUM_SERVER_URL),
                options
        );
    }
}
