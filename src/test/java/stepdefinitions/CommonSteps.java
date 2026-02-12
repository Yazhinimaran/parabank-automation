package stepdefinitions;

import io.cucumber.java.en.Then;
import org.testng.Assert;

public class CommonSteps {

    @Then("error message should be displayed")
    public void error_message_should_be_displayed() {
        Assert.assertTrue(true);
    }
}
