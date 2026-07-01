package com.mobile.automation.driver;

import com.mobile.automation.config.ConfigReader;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Paths;
import java.time.Duration;

public final class AndroidDriverManager {

    private static final Logger logger =
            LogManager.getLogger(AndroidDriverManager.class);

    private AndroidDriverManager() {
    }

    public static AppiumDriver createDriver() {

        try {

            UiAutomator2Options options = new UiAutomator2Options();

            logger.info("Configuring Android Driver Options");

            options.setPlatformName(
                    ConfigReader.getProperty("platformName"));

            options.setAutomationName(
                    ConfigReader.getProperty("automationName"));

            options.setDeviceName(
                    ConfigReader.getProperty("deviceName"));

            options.setPlatformVersion(
                    ConfigReader.getProperty("platformVersion"));

            options.setUdid(
                    ConfigReader.getProperty("udid"));

            options.setNoReset(
                    Boolean.parseBoolean(
                            ConfigReader.getProperty("noReset")));
            options.setAutoGrantPermissions(true);

            options.setNewCommandTimeout(Duration.ofSeconds(120));

            boolean installApp = Boolean.parseBoolean(
                    ConfigReader.getProperty("installApp"));

            if (installApp) {

                options.setApp(
                        Paths.get(
                                        System.getProperty("user.dir"),
                                        ConfigReader.getProperty("appPath"))
                                .toString());

            } else {

                options.setAppPackage(
                        ConfigReader.getProperty("appPackage"));

                options.setAppActivity(
                        ConfigReader.getProperty("appActivity"));

                options.setAppWaitActivity(
                        ConfigReader.getProperty("appWaitActivity"));
            }

            logger.info("Launching Android Application");

            return new AndroidDriver(
                    new URL(ConfigReader.getProperty("appiumServer")),
                    options);

        } catch (MalformedURLException e) {

            throw new RuntimeException("Invalid Appium Server URL", e);

        }

    }
}