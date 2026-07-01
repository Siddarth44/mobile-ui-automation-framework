package com.mobile.automation.driver;

import com.mobile.automation.config.ConfigReader;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;

import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Paths;

public class IOSDriverManager {

    private IOSDriverManager() {
    }

    public static AppiumDriver createDriver() {

        try {

            XCUITestOptions options = new XCUITestOptions();

            options.setPlatformName(
                    ConfigReader.getProperty("platformName"));

            options.setAutomationName(
                    ConfigReader.getProperty("automationName"));

            options.setDeviceName(
                    ConfigReader.getProperty("deviceName"));

            options.setPlatformVersion(
                    ConfigReader.getProperty("platformVersion"));

            options.setApp(
                    Paths.get(System.getProperty("user.dir"),
                                    ConfigReader.getProperty("appPath"))
                            .toString());

            return new IOSDriver(
                    new URL(ConfigReader.getProperty("appiumServer")),
                    options);

        } catch (MalformedURLException e) {

            throw new RuntimeException("Invalid Appium Server URL", e);

        }

    }

}