package com.example.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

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

    /**
     * Finds an element by its visible text.
     * First looks on the current screen; only if it is not there, scrolls a list to find it.
     * (UiScrollable alone fails on short screens that have nothing to scroll.)
     */
    private WebElement find(String text) {
        By onScreen = AppiumBy.androidUIAutomator("new UiSelector().text(\"" + text + "\")");
        return wait.until(d -> {
            List<WebElement> found = d.findElements(onScreen);
            if (!found.isEmpty()) {
                return found.get(0);
            }
            try {
                return d.findElement(itemWithText(text)); // scroll version
            } catch (Exception e) {
                return null; // not found yet: wait and try again
            }
        });
    }

    public void tapOn(String text) {
        find(text).click();
    }

    public boolean isVisible(String text) {
        try {
            return find(text).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
