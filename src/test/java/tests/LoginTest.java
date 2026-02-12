package tests;

import org.testng.annotations.Test;

import base.DriverSetup;
import pages.LoginPage;

public class LoginTest extends DriverSetup {

    @Test
    public void validLoginTest() {

        // Start browser
        initDriver();

        // Open application
        driver.get("https://parabank.parasoft.com/parabank/index.htm");

        // Create LoginPage object
        LoginPage login = new LoginPage(driver);

        // Perform login
        login.enterUsername("john");
        login.enterPassword("demo");
        login.clickLogin();

        // Close browser
        quitDriver();
    }
}
