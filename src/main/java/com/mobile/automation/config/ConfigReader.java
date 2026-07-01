package com.mobile.automation.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public final class ConfigReader {

    private static final Properties properties = new Properties();

    private ConfigReader() {
    }

    public static void loadProperties(String platform) {

        String configFile = String.format(
                "src/test/resources/config/%s.properties",
                platform.toLowerCase());

        try (FileInputStream fis = new FileInputStream(configFile)) {

            properties.clear();
            properties.load(fis);

        } catch (IOException e) {

            throw new RuntimeException(
                    "Unable to load configuration file: " + configFile, e);

        }
    }

    public static String getProperty(String key) {

        String value = properties.getProperty(key);

        if (value == null || value.trim().isEmpty()) {

            throw new RuntimeException(
                    "Property '" + key + "' is missing in the configuration file.");

        }

        return value.trim();
    }
}