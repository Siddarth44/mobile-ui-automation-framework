package com.mobile.automation.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;

public class LoginPage extends BasePage {

    @AndroidFindBy(accessibility = "test-Username")
    @iOSXCUITFindBy(accessibility = "test-Username")
    private WebElement usernameTextBox;

    @AndroidFindBy(accessibility = "test-Password")
    @iOSXCUITFindBy(accessibility = "test-Password")
    private WebElement passwordTextBox;

    @AndroidFindBy(accessibility = "test-LOGIN")
    @iOSXCUITFindBy(accessibility = "test-LOGIN")
    private WebElement loginButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Username and password do not match any user in this service.']")
    @iOSXCUITFindBy(accessibility = "test-Error message")
    private WebElement errorMessageLabel;

    private static final Logger logger =
            LogManager.getLogger(LoginPage.class);

    public void login(String username, String password) {

        logger.info("Logging in with user: {}", username);
        actions.enterText(usernameTextBox, username);
        actions.enterText(passwordTextBox, password);
        actions.click(loginButton);

    }

    public String getErrorMessage() {
        return actions.getText(errorMessageLabel);
    }

    public boolean isLoginPageDisplayed() {
        return actions.isDisplayed(loginButton);
    }
}