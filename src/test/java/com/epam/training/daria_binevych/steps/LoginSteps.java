package com.epam.training.daria_binevych.steps;

import com.epam.training.daria_binevych.pages.InventoryPage;
import com.epam.training.daria_binevych.pages.LoginPage;
import com.epam.training.daria_binevych.factory.Browser;
import com.epam.training.daria_binevych.factory.WebDriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

public class LoginSteps {

    private LoginPage loginPage;
    private String browserName;
    private WebDriver webDriver;
    private final Logger log = LoggerFactory.getLogger(LoginSteps.class);

    @After
    public void tearDown() {
        log.info("Ending test, quitting driver for thread.");
        webDriver.quit();
    }

    @Given("the user navigates to the Sauce Demo login page using {string}")
    public void userNavigatesToTheLoginPage(String browserName) {
        this.browserName = browserName;
        this.webDriver = WebDriverFactory.createDriver(Browser.getByNameIgnoreCase(browserName));
        loginPage = new LoginPage(webDriver);
        loginPage.navigateToLogin();
    }

    @Given("the user enters {string} and {string}")
    public void userEntersCredentials(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @When("the user clears both username and password fields")
    public void userClearsBothFields() {
        loginPage.clearUsername();
        loginPage.clearPassword();
    }

    @When("the user clears the password field only")
    public void userClearsPasswordFieldOnly() {
        loginPage.clearPassword();
    }

    @And("the user attempts to login")
    public void userAttemptsToLogin() {
        loginPage.clickLogin();
    }

    @Then("the error message should be {string}")
    public void errorMessageShouldBe(String expectedMessage) {
        String actualMessage = loginPage.getErrorMessage();
        log.info("Asserting actual message against expected: {}", expectedMessage);
        assertThat(
                "Error message validation failed. Browser: " + browserName,
                actualMessage,
                equalTo(expectedMessage)
        );
        log.info("Assertion passed: Error message is correct.");
    }

    @Then("the app logo text should be {string}")
    public void thePageTitleShouldBe(String expectedAppLogoText) {
        log.info("Validating successful login and app logo text: {}", expectedAppLogoText);
        InventoryPage inventoryPage = new InventoryPage(webDriver);
        String actualAppLogoText = inventoryPage.getAppLogoText();
        assertThat(
                "Expected to be on the inventory page with app logo text '" + expectedAppLogoText + "'",
                actualAppLogoText,
                equalTo(expectedAppLogoText)
        );
        log.info("Login successful - inventory page loaded correctly with app logo text '{}'", expectedAppLogoText);
    }
}