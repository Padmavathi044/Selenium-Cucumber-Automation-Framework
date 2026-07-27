package runner;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "resources/features/Login.feature",
        glue = {"stepDefinition", "hooks"},
        plugin = {"pretty","html:target/cucumber-report.html"},

        monochrome = true,
        publish = true
)
public class TestRunner extends AbstractTestNGCucumberTests {
	 @Override
	    @DataProvider(parallel = true)

	    public Object[][] scenarios() {

	        return super.scenarios();
	 }
}