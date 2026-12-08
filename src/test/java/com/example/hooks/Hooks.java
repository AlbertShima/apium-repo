package com.example.hooks;

import com.example.driver.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;

/**
 * Hooks run automatically before and after EVERY scenario.
 */
public class Hooks {

    @Before
    public void setUp() {
        DriverManager.startDriver(); // opens the app on the device
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed() && DriverManager.getDriver() != null) {
            // Attach a screenshot to the HTML report when a scenario fails
            byte[] png = DriverManager.getDriver().getScreenshotAs(OutputType.BYTES);
            scenario.attach(png, "image/png", "failure-screenshot");
        }
        DriverManager.quitDriver(); // closes the session
    }
}
