package com.mobile.automation.pages;

import io.appium.java_client.pagefactory.AndroidFindBy;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;

public class ProductsPage extends BasePage {

    private static final Logger logger =
            LogManager.getLogger(ProductsPage.class);

    @AndroidFindBy(accessibility = "test-PRODUCTS")
    private WebElement productsTitle;

    @AndroidFindBy(accessibility = "test-Menu")
    private WebElement menuButton;

    @AndroidFindBy(accessibility = "test-Cart")
    private WebElement cartButton;

    @AndroidFindBy(accessibility = "test-ADD TO CART")
    private WebElement addToCartButton;

    public boolean isProductsPageDisplayed() {
        return actions.isDisplayed(productsTitle);
    }

    public void addProductToCart() {
        logger.info("Adding product to cart");
        actions.click(addToCartButton);
    }

    public void openCart() {
        logger.info("Opening cart");
        actions.click(cartButton);
    }

    public void openMenu() {
        logger.info("Opening side menu");
        actions.click(menuButton);
    }
}