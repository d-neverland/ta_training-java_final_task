package com.epam.training.daria_binevych.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class InventoryPage {

    private final WebDriverWait wait;
    private final By logo = By.xpath("//*[@class='app_logo']");

    public InventoryPage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getAppLogoText() {
        WebElement appLogoElement = wait.until(ExpectedConditions.visibilityOfElementLocated(logo));
        return appLogoElement.getText();
    }
}