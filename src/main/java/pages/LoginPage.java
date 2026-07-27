package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import managers.TestDataManager;

public class LoginPage extends BasePage {


    public LoginPage(WebDriver driver) {

        super(driver);

        PageFactory.initElements(driver, this);

    }


    // ===================== Locators =====================

    @FindBy(id = "user-name")
    private WebElement txtUsername;


    @FindBy(id = "password")
    private WebElement txtPassword;


    @FindBy(id = "login-button")
    private WebElement btnLogin;


    @FindBy(xpath = "//h3[@data-test='error']")
    private WebElement lblError;



    // ===================== Business Methods =====================


    public void login(String testCaseID) {


        String username =
                TestDataManager.getData(
                        "Login",
                        testCaseID,
                        "Username"
                );


        String password =
                TestDataManager.getData(
                        "Login",
                        testCaseID,
                        "Password"
                );


        actions.enterText(
                txtUsername,
                username
        );


        actions.enterText(
                txtPassword,
                password
        );


        actions.click(
                btnLogin
        );

    }



    public void verifyLogin(String testCaseID) {


        String expectedResult =
                TestDataManager.getData(
                        "Login",
                        testCaseID,
                        "ExpectedResult"
                );


        if(expectedResult.equalsIgnoreCase("Success")) {


            if(driver.getCurrentUrl()
                    .contains("inventory")) {


                System.out.println(
                        "Login Successful"
                );


            } else {


                throw new RuntimeException(
                        "Login Failed"
                );

            }


        }
        else {


            if(lblError.isDisplayed()) {


                System.out.println(
                        "Error message displayed"
                );


            } else {


                throw new RuntimeException(
                        "Error message not displayed"
                );

            }

        }


    }


}