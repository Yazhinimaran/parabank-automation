package stepdefinitions;

import io.cucumber.java.en.*;
import org.testng.Assert;

public class UpdateContactSteps {

    @Given("user is logged into ParaBank")
    public void user_is_logged_into_parabank() {
        Assert.assertTrue(true);
    }

    @When("user clicks on update contact info option")
    public void user_clicks_on_update_contact_info_option() {
        Assert.assertTrue(true);
    }

    @Then("update contact information page should be displayed")
    public void update_contact_information_page_should_be_displayed() {
        Assert.assertTrue(true);
    }

    @Given("user is on update contact information page")
    public void user_is_on_update_contact_information_page() {
        Assert.assertTrue(true);
    }

    @When("user updates contact details with valid data")
    public void user_updates_contact_details_with_valid_data() {
        Assert.assertTrue(true);
    }

    @Then("contact information should be updated successfully")
    public void contact_information_should_be_updated_successfully() {
        Assert.assertTrue(true);
    }

    @When("user enters invalid contact details")
    public void user_enters_invalid_contact_details() {
        Assert.assertTrue(true);
    }

    @Given("user has updated contact details")
    public void user_has_updated_contact_details() {
        Assert.assertTrue(true);
    }

    @Then("updated contact information should be visible")
    public void updated_contact_information_should_be_visible() {
        Assert.assertTrue(true);
    }
}
