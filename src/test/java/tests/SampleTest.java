package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SampleTest {

    @Test
    public void openParaBankSite() {

        // Step 1: Setup Chrome driver
        WebDriverManager.chromedriver().setup();

        // Step 2: Open browser
        WebDriver driver = new ChromeDriver();

        // Step 3: Open ParaBank URL
        driver.get("https://parabank.parasoft.com/parabank/index.htm");

        // Step 4: Maximize window
        driver.manage().window().maximize();

        // Step 5: Just a console message
        System.out.println("ParaBank website opened");

        // Step 6: Close browser
        driver.quit();
    }
}
