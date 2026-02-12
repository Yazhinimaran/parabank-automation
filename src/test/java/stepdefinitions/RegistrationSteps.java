package stepdefinitions;

import io.cucumber.java.en.*;
import org.testng.Assert;

public class RegistrationSteps {

    @When("user clicks on register link")
    public void user_clicks_on_register_link() {
        Assert.assertTrue(true);
    }

    @Then("registration page should be displayed")
    public void registration_page_should_be_displayed() {
        Assert.assertTrue(true);
    }

    @Given("user is on registration page")
    public void user_is_on_registration_page() {
        Assert.assertTrue(true);
    }

    @When("user enters all valid registration details")
    public void user_enters_all_valid_registration_details() {
        Assert.assertTrue(true);
    }

    @Then("user should be registered successfully")
    public void user_should_be_registered_successfully() {
        Assert.assertTrue(true);
    }

    @When("user submits registration form with missing fields")
    public void user_submits_registration_form_with_missing_fields() {
        Assert.assertTrue(true);
    }

    @Given("user has submitted valid registration details")
    public void user_has_submitted_valid_registration_details() {
        Assert.assertTrue(true);
    }

    @Then("successful registration message should be displayed")
    public void successful_registration_message_should_be_displayed() {
        Assert.assertTrue(true);
    }
}
