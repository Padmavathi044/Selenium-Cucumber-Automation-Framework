package stepDefinition;

import driver.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import managers.PageObjectManager;
import pages.LoginPage;

public class LoginSteps {

    private LoginPage loginPage;

    @Given("User launches SauceDemo application")
    public void user_launches_the_saucedemo_application() {

        loginPage = new PageObjectManager(DriverFactory.getDriver())
                .getLoginPage();

    }

    @When("User logs in using {string}")
    public void user_logs_in_using(String testCaseID) {

        loginPage.login(testCaseID);

    }

    @Then("Verify the login result for {string}")
    public void verify_the_login_result(String testCaseID) {

        loginPage.verifyLogin(testCaseID);

    }

}