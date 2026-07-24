package com.automation.config;

import io.appium.java_client.android.options.UiAutomator2Options;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public final class CapabilitiesManager {

    private static final String PLATFORM_NAME = "Android";
    private static final String AUTOMATION_NAME = "UiAutomator2";
    private static final String DEVICE_NAME = "emulator-5554";
    private static final String UDID = "emulator-5554";

    private static final String APK_NAME =
            "Android.SauceLabs.Mobile.Sample.app.apk";

    private CapabilitiesManager() {
        // impide crear objetos de esta clase con "new"
    }

    public static UiAutomator2Options getAndroidOptions() {

        Path apkPath = Paths.get(
                System.getProperty("user.dir"),
                "apps",
                APK_NAME
        ).toAbsolutePath().normalize();

        validarExistenciaApk(apkPath);

        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName(PLATFORM_NAME);
        options.setAutomationName(AUTOMATION_NAME);
        options.setDeviceName(DEVICE_NAME);
        options.setUdid(UDID);
        options.setApp(apkPath.toString());
        options.setAppWaitActivity("*");

        return options;
    }

    private static void validarExistenciaApk(Path apkPath) {

        if (!Files.exists(apkPath)) {
            throw new IllegalStateException(
                    "No se encontro la APK en la ruta: " + apkPath
            );
        }
    }
}
