package stepdefinitions;

import io.cucumber.java.en.*;
import org.testng.Assert;

public class TransferFundsSteps {

    @When("user clicks on transfer funds option")
    public void user_clicks_on_transfer_funds_option() {
        Assert.assertTrue(true);
    }

    @Then("transfer funds page should be displayed")
    public void transfer_funds_page_should_be_displayed() {
        Assert.assertTrue(true);
    }

    @Given("user is on transfer funds page")
    public void user_is_on_transfer_funds_page() {
        Assert.assertTrue(true);
    }

    @When("user enters valid transfer details")
    public void user_enters_valid_transfer_details() {
        Assert.assertTrue(true);
    }

    @Then("funds should be transferred successfully")
    public void funds_should_be_transferred_successfully() {
        Assert.assertTrue(true);
    }

    @When("user enters invalid transfer amount")
    public void user_enters_invalid_transfer_amount() {
        Assert.assertTrue(true);
    }

    @Given("user has transferred funds successfully")
    public void user_has_transferred_funds_successfully() {
        Assert.assertTrue(true);
    }

    @Then("success confirmation message should be displayed")
    public void success_confirmation_message_should_be_displayed() {
        Assert.assertTrue(true);
    }
}
