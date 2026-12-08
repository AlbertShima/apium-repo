package com.example.steps;

import com.example.driver.DriverManager;
import com.example.pages.ApiDemosPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Step definitions: each method is linked to a sentence in the .feature file.
 * {string} captures the text between quotes and passes it in as a parameter.
 */
public class ApiDemosSteps {

    private ApiDemosPage page() {
        return new ApiDemosPage(DriverManager.getDriver());
    }

    @Given("the ApiDemos app is open")
    public void theApiDemosAppIsOpen() {
        assertTrue(page().isOpen(), "ApiDemos home screen did not appear");
    }

    @When("I tap on {string}")
    public void iTapOn(String text) {
        page().tapOn(text);
    }

    @Then("I should see {string}")
    public void iShouldSee(String text) {
        assertTrue(page().isVisible(text), "Expected to see: " + text);
    }
}
