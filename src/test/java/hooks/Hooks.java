package hooks;

import com.aventstack.extentreports.Status;

import driver.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import reports.ExtentTestManager;
import reports.ReportManager;
import utilities.ScreenshotUtil;

public class Hooks {

    @Before
    public void beforeScenario(Scenario scenario) {

        DriverFactory.initializeDriver();

        ExtentTestManager.setTest(
                ReportManager.getReport().createTest(scenario.getName()));

    }

    @After
    public void afterScenario(Scenario scenario) {

        if (scenario.isFailed()) {

            ScreenshotUtil.capture(
                    DriverFactory.getDriver(),
                    scenario.getName());

            ExtentTestManager.getTest()
                    .log(Status.FAIL, "Scenario Failed");

        } else {

            ExtentTestManager.getTest()
                    .log(Status.PASS, "Scenario Passed");
        }

        DriverFactory.quitDriver();

        ExtentTestManager.unload();

        ReportManager.getReport().flush();

    }
}