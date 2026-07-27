package pages;

import org.openqa.selenium.WebDriver;

import commonReusabilityMethods.CommonActions;

public class BasePage {

    protected WebDriver driver;
    protected CommonActions actions;

    public BasePage(WebDriver driver) {

        this.driver = driver;
        this.actions = new CommonActions(driver);

    }

}