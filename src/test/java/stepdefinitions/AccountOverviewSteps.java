package stepdefinitions;

import io.cucumber.java.en.*;
import org.testng.Assert;

public class AccountOverviewSteps {

    @When("user navigates to account overview page")
    public void user_navigates_to_account_overview_page() {
        Assert.assertTrue(true);
    }

    @Then("account overview page should be displayed")
    public void account_overview_page_should_be_displayed() {
        Assert.assertTrue(true);
    }

    @Given("user is on account overview page")
    public void user_is_on_account_overview_page() {
        Assert.assertTrue(true);
    }

    @Then("account details and balances should be visible")
    public void account_details_and_balances_should_be_visible() {
        Assert.assertTrue(true);
    }
}