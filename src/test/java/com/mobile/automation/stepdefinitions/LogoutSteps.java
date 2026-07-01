package com.mobile.automation.stepdefinitions;

import com.mobile.automation.managers.PageObjectManager;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LogoutSteps {

    private final PageObjectManager pageManager = new PageObjectManager();

    @When("the user logs out")
    public void logout() {

        pageManager.getProductsPage().openMenu();

        pageManager.getMenuPage().logout();

    }

    @Then("the login page should be displayed")
    public void verifyLoginPage() {

        Assert.assertTrue(
                pageManager.getLoginPage()
                        .isLoginPageDisplayed());

    }

}