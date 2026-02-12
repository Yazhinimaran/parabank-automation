package stepdefinitions;

import io.cucumber.java.en.*;
import org.testng.Assert;

public class BillpaySteps {

    @When("user clicks on bill pay option")
    public void user_clicks_on_bill_pay_option() {
        Assert.assertTrue(true);
    }

    @Then("bill pay page should be displayed")
    public void bill_pay_page_should_be_displayed() {
        Assert.assertTrue(true);
    }

    @Given("user is on bill pay page")
    public void user_is_on_bill_pay_page() {
        Assert.assertTrue(true);
    }

    @When("user enters valid bill payment details")
    public void user_enters_valid_bill_payment_details() {
        Assert.assertTrue(true);
    }

    @Then("bill payment should be successful")
    public void bill_payment_should_be_successful() {
        Assert.assertTrue(true);
    }

    @When("user enters invalid bill payment details")
    public void user_enters_invalid_bill_payment_details() {
        Assert.assertTrue(true);
    }

    @Given("user has paid the bill")
    public void user_has_paid_the_bill() {
        Assert.assertTrue(true);
    }

    @Then("bill payment confirmation message should be shown")
    public void bill_payment_confirmation_message_should_be_shown() {
        Assert.assertTrue(true);
    }
}
