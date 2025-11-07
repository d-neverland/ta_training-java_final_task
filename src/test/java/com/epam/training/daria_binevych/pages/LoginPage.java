package com.epam.training.daria_binevych.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class LoginPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final Logger log = LoggerFactory.getLogger(LoginPage.class);
    private final By usernameInput = By.xpath("//*[@id=\"user-name\"]");
    private final By passwordInput = By.xpath("//*[@id=\"password\"]");
    private final By loginButton = By.xpath("//*[@id=\"login-button\"]");
    private final By errorContainer = By.xpath("//*[@id=\"login_button_container\"]/div/form/div[3]");

    private static final String URL = "https://www.saucedemo.com/";

    public LoginPage(WebDriver webDriver) {
        this.driver = webDriver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void navigateToLogin() {
        log.info("Navigating to URL: " + URL);
        driver.get(URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput));
    }

    public void enterUsername(String username) {
        log.info("Entering username: {}", username);
        driver.findElement(usernameInput).sendKeys(username);
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput));
        element.clear();
        element.sendKeys(username);
    }

    public void enterPassword(String password) {
        log.info("Entering password: {}", password);
        driver.findElement(passwordInput).sendKeys(password);
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput));
        element.clear();
        element.sendKeys(password);
    }

    public void clearUsername() {
        log.info("Clearing username input.");
        clearField(usernameInput);
    }

    public void clearPassword() {
        log.info("Clearing password input.");
        clearField(passwordInput);
    }

    public void clickLogin() {
        log.info("Clicking the Login button.");
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        button.click();
    }

    public String getErrorMessage() {
        WebElement errorElement = driver.findElement(errorContainer);
        String errorMessage = errorElement.getText();
        log.info("Captured error message: {}", errorMessage);
        return errorMessage;
    }

    private void clearField(By locator) {
        WebElement element = driver.findElement(locator);
        element.sendKeys(Keys.CONTROL + "a");
        element.sendKeys(Keys.DELETE);
    }
}