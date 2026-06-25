package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.DriverFactory;
import utils.ScreenshotUtils;

import java.io.ByteArrayInputStream;

public class Hooks {

    @Before
    public void setUp() {

        System.out.println("Before Hook Running");
        DriverFactory.initDriver();
    }

    @After
    public void tearDown(Scenario scenario) {
        System.out.println("After Hook Running");

        try {

            if (scenario.isFailed()) {

                byte[] screenshot =
                        ScreenshotUtils.captureScreenshot();

               /* Allure.addAttachment(
                        "Failure Screenshot",
                        "image/png",
                        new ByteArrayInputStream(screenshot),
                        ".png"
                ); */

                System.out.println(
                        "Screenshot attached to Allure report"
                );
            }

        } catch (Exception e) {

            System.out.println(
                    "Failed to capture screenshot : "
                            + e.getMessage()
            );
        }

        DriverFactory.quitDriver();
    }
}
