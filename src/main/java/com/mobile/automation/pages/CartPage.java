package com.mobile.automation.pages;

import io.appium.java_client.pagefactory.AndroidFindBy;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;

public class CartPage extends BasePage {

    private static final Logger logger =
            LogManager.getLogger(CartPage.class);

    @AndroidFindBy(accessibility = "test-Cart Content")
    private WebElement cartContent;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Sauce Labs Backpack']")
    private WebElement productTitle;

    @AndroidFindBy(accessibility = "test-CONTINUE SHOPPING")
    private WebElement continueShoppingButton;

    @AndroidFindBy(accessibility = "test-CHECKOUT")
    private WebElement checkoutButton;

    public boolean isCartDisplayed() {
        return actions.isDisplayed(cartContent);
    }

    public String getProductTitle() {
        return actions.getText(productTitle);
    }

    public void clickContinueShopping() {

        logger.info("Clicking Continue Shopping");
        actions.click(continueShoppingButton);
    }

    public void clickCheckout() {
        actions.click(checkoutButton);
    }
}