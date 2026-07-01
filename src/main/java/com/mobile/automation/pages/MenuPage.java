package com.mobile.automation.pages;

import io.appium.java_client.pagefactory.AndroidFindBy;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;

public class MenuPage extends BasePage {

    private static final Logger logger =
            LogManager.getLogger(MenuPage.class);

    @AndroidFindBy(accessibility = "test-LOGOUT")
    private WebElement logoutButton;

    @AndroidFindBy(accessibility = "test-Close")
    private WebElement closeButton;

    public void logout() {
        logger.info("Logging out");
        actions.click(logoutButton);
    }

    public void closeMenu() {
        actions.click(closeButton);
    }
}