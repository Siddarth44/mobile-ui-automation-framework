package com.mobile.automation.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {
                "com.mobile.automation.stepdefinitions",
                "com.mobile.automation.hooks"
        },
        plugin = {
                "pretty",
                "summary",
                "html:reports/cucumber-report.html",
                "json:reports/cucumber.json"
        },
        monochrome = true,
        publish = false,
        tags = "@smoke"
)

public class TestRunner extends AbstractTestNGCucumberTests {

}