package com.mobile.automation.pages;

import com.mobile.automation.driver.DriverFactory;
import com.mobile.automation.utilities.CommonActions;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.support.PageFactory;

public abstract class BasePage {

    protected AppiumDriver driver;
    protected CommonActions actions;

    protected BasePage() {

        driver = DriverFactory.getDriver();

        actions = new CommonActions(driver);

        PageFactory.initElements(
                new AppiumFieldDecorator(driver),
                this);
    }
}