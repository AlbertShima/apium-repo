package com.example.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object: keeps all the "how do I find things on screen" code in one place,
 * so the step definitions stay short and readable.
 */
public class ApiDemosPage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    public ApiDemosPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** Locator for a list item by its visible text, scrolling down if needed. */
    private By itemWithText(String text) {
        return AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))"
                        + ".scrollIntoView(new UiSelector().text(\"" + text + "\"))");
    }

    public boolean isOpen() {
        // The ApiDemos home screen has a "Views" item
        return isVisible("Views");
    }

    public void tapOn(String text) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(itemWithText(text)));
        element.click();
    }

    public boolean isVisible(String text) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(itemWithText(text))).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
