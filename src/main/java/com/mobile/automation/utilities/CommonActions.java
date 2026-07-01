package com.mobile.automation.utilities;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Collections;

public class CommonActions {

    private final AppiumDriver driver;
    private final WebDriverWait wait;

    private static final int DEFAULT_TIMEOUT = 10;

    public CommonActions(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
    }

    public WebElement waitForVisibility(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    private WebElement waitForClickable(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public void click(WebElement element) {
        waitForClickable(element).click();
    }

    public void enterText(WebElement element, String text) {
        WebElement webElement = waitForVisibility(element);
        webElement.clear();
        webElement.sendKeys(text);
    }

    public String getText(WebElement element) {
        return waitForVisibility(element).getText();
    }

    public boolean isDisplayed(WebElement element) {
        try {
            return waitForVisibility(element).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

   /* public void hideKeyboard() {
        try {
            driver.hideKeyboard();
        } catch (Exception ignored) {
        }
    }*/

    public void scrollToText(String text) {

        driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(text(\""
                                + text + "\"))"));
    }

    public String waitForText(WebElement element) {

        wait.until(ExpectedConditions.visibilityOf(element));

        wait.until(driver -> !element.getText().trim().isEmpty());

        return element.getText().trim();
    }

    public File takeScreenshot(String fileName) {

        File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        File folder = new File("screenshots");
        if (!folder.exists()) {
            folder.mkdirs();
        }

        File destination = new File(
                folder,
                fileName + "_" + System.currentTimeMillis() + ".png");

        try {
            FileUtils.copyFile(source, destination);
        } catch (IOException e) {
            throw new RuntimeException("Unable to capture screenshot", e);
        }

        return destination;
    }
    public void swipeUp() {

        Dimension size = driver.manage().window().getSize();

        int startX = size.width / 2;

        int startY = (int) (size.height * 0.8);

        int endY = (int) (size.height * 0.2);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(Duration.ZERO,
                PointerInput.Origin.viewport(),
                startX,
                startY));

        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

        swipe.addAction(finger.createPointerMove(Duration.ofMillis(700),
                PointerInput.Origin.viewport(),
                startX,
                endY));

        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
    }

}