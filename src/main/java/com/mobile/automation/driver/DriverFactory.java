package com.mobile.automation.driver;

import com.mobile.automation.config.ConfigReader;
import io.appium.java_client.AppiumDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class DriverFactory {

    private static final Logger logger =
            LogManager.getLogger(DriverFactory.class);

    private DriverFactory() {
        // Prevent instantiation
    }

    public static void initializeDriver() {


        // Default to Android if not passed
        String platform = System.getProperty("platform", "android");

        logger.info("Selected Platform : {}", platform);

        // Load corresponding properties file
        ConfigReader.loadProperties(platform);

        AppiumDriver driver;

        switch (platform.toLowerCase()) {

            case "android":
                logger.info("Creating Android Driver");
                driver = AndroidDriverManager.createDriver();
                break;

            case "ios":
                logger.info("Creating iOS Driver");
                driver = IOSDriverManager.createDriver();
                break;

            default:
                throw new IllegalArgumentException(
                        "Unsupported platform : " + platform);
        }

        DriverManager.setDriver(driver);
    }

    public static AppiumDriver getDriver() {
        return DriverManager.getDriver();
    }

    public static void quitDriver() {

        AppiumDriver driver = DriverManager.getDriver();

        if (driver != null) {
            driver.quit();
            DriverManager.unload();
        }
    }
}