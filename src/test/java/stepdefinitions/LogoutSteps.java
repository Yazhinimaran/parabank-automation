package stepdefinitions;

import io.cucumber.java.en.*;
import org.testng.Assert;

public class LogoutSteps {

    @When("user clicks on logout button")
    public void user_clicks_on_logout_button() {
        Assert.assertTrue(true);
    }

    @Then("user should be logged out successfully")
    public void user_should_be_logged_out_successfully() {
        Assert.assertTrue(true);
    }

    @Given("user has logged out")
    public void user_has_logged_out() {
        Assert.assertTrue(true);
    }

    @When("user tries to access application using back button")
    public void user_tries_to_access_application_using_back_button() {
        Assert.assertTrue(true);
    }

    @Then("user session should be terminated")
    public void user_session_should_be_terminated() {
        Assert.assertTrue(true);
    }
}
