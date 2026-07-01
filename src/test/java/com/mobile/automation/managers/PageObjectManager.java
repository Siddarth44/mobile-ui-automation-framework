package com.mobile.automation.managers;

import com.mobile.automation.pages.CartPage;
import com.mobile.automation.pages.LoginPage;
import com.mobile.automation.pages.MenuPage;
import com.mobile.automation.pages.ProductsPage;

public class PageObjectManager {

    private LoginPage loginPage;
    private ProductsPage productsPage;
    private MenuPage menuPage;
    private CartPage cartPage;

    public LoginPage getLoginPage() {

        if (loginPage == null) {
            loginPage = new LoginPage();
        }

        return loginPage;
    }

    public ProductsPage getProductsPage() {

        if (productsPage == null) {
            productsPage = new ProductsPage();
        }

        return productsPage;
    }

    public MenuPage getMenuPage() {

        if (menuPage == null) {
            menuPage = new MenuPage();
        }

        return menuPage;
    }

    public CartPage getCartPage() {

        if (cartPage == null) {
            cartPage = new CartPage();
        }

        return cartPage;
    }

}