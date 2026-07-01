package com.mobile.automation.stepdefinitions;

import com.mobile.automation.managers.PageObjectManager;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class CartSteps {

    private final PageObjectManager pageManager = new PageObjectManager();

    @When("the user adds a product to the cart")
    public void addProduct() {

        pageManager.getProductsPage()
                .addProductToCart();

    }

    @Then("the product should be added successfully")
    public void verifyProductAdded() {

        pageManager.getProductsPage().openCart();

        Assert.assertTrue(
                pageManager.getCartPage().isCartDisplayed());

        Assert.assertEquals(
                pageManager.getCartPage().getProductTitle(),
                "Sauce Labs Backpack");

    }

}