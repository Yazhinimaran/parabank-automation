package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Hooks {

    public static WebDriver driver;

    @After
    public void takeScreenshotOnFailure(Scenario scenario) {
        try {
            if (scenario.isFailed() && driver != null) {

                File srcFile = ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.FILE);

                String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss")
                        .format(new Date());

                String screenshotPath =
                        "target/screenshots/" + scenario.getName()
                                .replaceAll(" ", "_") + "_" + timestamp + ".png";

                FileUtils.copyFile(srcFile, new File(screenshotPath));

                System.out.println("Screenshot captured: " + screenshotPath);
            }
        } catch (Exception e) {
            System.out.println("Screenshot capture failed: " + e.getMessage());
        }
    }
}
