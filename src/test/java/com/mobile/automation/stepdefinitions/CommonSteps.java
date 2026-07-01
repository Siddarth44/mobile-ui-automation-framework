package com.mobile.automation.stepdefinitions;

import com.mobile.automation.managers.PageObjectManager;
import io.cucumber.java.en.Given;

public class CommonSteps {

    private final PageObjectManager pageManager = new PageObjectManager();

    @Given("the user launches the application")
    public void launchApplication() {
        // App is already launched by Hooks
    }

    @Given("the user is logged into the application")
    public void userIsLoggedIntoApplication() {

        pageManager.getLoginPage()
                .login("standard_user", "secret_sauce");
    }
}