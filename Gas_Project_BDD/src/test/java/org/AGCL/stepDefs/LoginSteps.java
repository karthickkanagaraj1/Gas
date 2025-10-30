package org.AGCL.stepDefs;

import Utility.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.AGCL.pages.LoginPage;
import org.testng.Assert;

public class LoginSteps extends Base {
    public LoginPage loginPage;

    // The setup and teardown are now handled by the Hooks class.
    // This constructor ensures the page object is ready for each scenario.
    public LoginSteps() {
        this.loginPage = new LoginPage(driver);
    }

    @Given("I am on the AGCL login page")
    public void i_am_on_the_agcl_login_page() {
        driver.get("https://mdm-agcl-tnd.esyasoft.com/");
    }

    @Given("I am logged in with valid credentials")
    public void i_am_logged_in_with_valid_credentials() {
        i_am_on_the_agcl_login_page();
        i_have_entered_a_valid_username_and_password();
        i_click_on_the_login_button();
    }

    @Given("I have entered a valid username and password")
    public void i_have_entered_a_valid_username_and_password() {
        loginPage.enterUsername("Testadmin@esyasoft.com");
        loginPage.enterPassword("Esya@888");
    }

    @Given("I have entered an invalid username {string} and password {string}")
    public void i_have_entered_an_invalid_username_and_password(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @When("I click on the login button")
    public void i_click_on_the_login_button() {
        loginPage.clickLoginButton();
    }

    @Then("I should be logged in successfully")
    public void i_should_be_logged_in_successfully() {
        Assert.assertTrue(loginPage.checkHomeLink(), "Login was not successful as the Home link was not found.");
    }

    @Then("I should see an error message indicating {string}")
    public void i_should_see_an_error_message_indicating(String expectedError) {
        String actualError = loginPage.getErrorMessage();
        Assert.assertTrue(actualError.contains(expectedError),
                "Expected error message '" + expectedError + "' was not found in '" + actualError + "'");
    }
}