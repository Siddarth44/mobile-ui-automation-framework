package com.mobile.automation.hooks;

import com.mobile.automation.driver.DriverFactory;
import com.mobile.automation.utilities.CommonActions;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks {

    private static final Logger logger =
            LogManager.getLogger(Hooks.class);

    @Before
    public void setUp() {
        logger.info("Initializing Appium driver");
        DriverFactory.initializeDriver();
    }

    @After
    public void tearDown(Scenario scenario) {

        if (DriverFactory.getDriver() != null) {

            if (scenario.isFailed()) {

                logger.error("Scenario Failed : {}", scenario.getName());

                // Save screenshot to screenshots folder
                new CommonActions(DriverFactory.getDriver())
                        .takeScreenshot(scenario.getName());

                // Attach screenshot to Cucumber report
                byte[] screenshot =
                        ((TakesScreenshot) DriverFactory.getDriver())
                                .getScreenshotAs(OutputType.BYTES);

                scenario.attach(
                        screenshot,
                        "image/png",
                        scenario.getName());
            }

            logger.info("Closing Appium Driver");

            DriverFactory.quitDriver();
        }
    }
}