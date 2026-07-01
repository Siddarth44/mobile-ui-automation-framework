package com.mobile.automation.stepdefinitions;

import com.mobile.automation.managers.PageObjectManager;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LoginSteps {

    private final PageObjectManager pageManager = new PageObjectManager();

    @When("the user logs in with username {string} and password {string}")
    public void login(String username, String password) {

        pageManager.getLoginPage()
                .login(username, password);

    }

    @Then("the products page should be displayed")
    public void verifyProductsPage() {

        Assert.assertTrue(
                pageManager.getProductsPage()
                        .isProductsPageDisplayed());

    }

    @Then("an error message should be displayed")
    public void verifyErrorMessage() {

        String error =
                pageManager.getLoginPage()
                        .getErrorMessage();

        System.out.println("Error Message : " + error);
        Assert.assertEquals(
                error,
                "Username and password do not match any user in this service.");

    }

}