package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.DriverSetup;
import pages.LoginPage;

public class LoginValidationTest extends DriverSetup {

    @Test
    public void validLoginTest() {

        initDriver();
        driver.get("https://parabank.parasoft.com/parabank/index.htm");

        LoginPage login = new LoginPage(driver);

        login.enterUsername("john");
        login.enterPassword("demo");
        login.clickLogin();

        // Assertion
        Assert.assertTrue(login.isLoginSuccessful(),
                "Login failed: Accounts Overview not displayed");

        quitDriver();
    }

    @Test
    public void invalidLoginTest() {

        initDriver();
        driver.get("https://parabank.parasoft.com/parabank/index.htm");

        LoginPage login = new LoginPage(driver);

        login.enterUsername("wronguser");
        login.enterPassword("wrongpass");
        login.clickLogin();

        String actualError = login.getErrorMessage();

        Assert.assertEquals(actualError,
                "The username and password could not be verified.",
                "Incorrect error message displayed");

        quitDriver();
    }
}
