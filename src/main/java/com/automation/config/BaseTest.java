package com.automation.config;

import com.automation.driver.DriverContext;
import com.automation.driver.DriverFactory;
import io.appium.java_client.android.AndroidDriver;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.File;
import java.net.MalformedURLException;

public class BaseTest {

    protected AndroidDriver driver;

    @BeforeClass(alwaysRun = true)
    public void setUp() throws MalformedURLException {

        driver = DriverFactory.createAndroidDriver();
        DriverContext.setDriver(driver);
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {

        DriverContext.quitDriver();
        driver = null;
    }

    public String tomarCaptura(String nombre) {

        try {
            File origen = driver.getScreenshotAs(OutputType.FILE);

            String carpeta =
                    System.getProperty("user.dir")
                            + "/target/reports/screenshots/";

            File directorio = new File(carpeta);

            if (!directorio.exists()) {
                directorio.mkdirs();
            }

            String rutaCompleta = carpeta + nombre + ".png";
            File destino = new File(rutaCompleta);

            FileUtils.copyFile(origen, destino);

            return "screenshots/" + nombre + ".png";

        } catch (Exception e) {
            throw new RuntimeException(
                    "Error al tomar la captura: " + e.getMessage(),
                    e
            );
        }
    }
}
