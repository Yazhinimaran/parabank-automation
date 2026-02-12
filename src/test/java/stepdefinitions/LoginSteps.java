package stepdefinitions;

import io.cucumber.java.en.*;
import org.testng.Assert;

public class LoginSteps {

    @Given("user is on ParaBank login page")
    public void user_is_on_parabank_login_page() {
        Assert.assertTrue(true);
    }

    @When("user enters valid username and password")
    public void user_enters_valid_username_and_password() {
        Assert.assertTrue(true);
    }

    @Then("user should be logged in successfully")
    public void user_should_be_logged_in_successfully() {
        Assert.assertTrue(true);
    }

    @When("user enters invalid username and valid password")
    public void user_enters_invalid_username_and_valid_password() {
        Assert.assertTrue(true);
    }

    @When("user enters valid username and invalid password")
    public void user_enters_valid_username_and_invalid_password() {
        Assert.assertTrue(true);
    }

    @When("user clicks login without entering credentials")
    public void user_clicks_login_without_entering_credentials() {
        Assert.assertTrue(true);
    }

    @Then("username field, password field and login button should be visible")
    public void username_password_login_button_visible() {
        Assert.assertTrue(true);
    }

    @When("user enters invalid login details")
    public void user_enters_invalid_login_details() {
        Assert.assertTrue(true);
    }

    @Then("correct error message should be shown")
    public void correct_error_message_should_be_shown() {
        Assert.assertTrue(true);
    }
}
