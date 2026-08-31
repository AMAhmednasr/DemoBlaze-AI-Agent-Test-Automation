package Pages;

import bots.ActionsBots;
import io.qameta.allure.Step;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

public class LoginPage {

    // Variables

    private WebDriver driver;
    private ActionsBots actionsBots;

    // Locators
    private final By userName = By.id("user-name");
    private final By password = By.id("password");
    private final By loginBtn = By.id("login-button");


    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.actionsBots = new ActionsBots(driver);
    }

    // Actions
    @Step("Login to web portal with username: {username} and password: {pass}")
    public LoginPage login(String username, String pass) {
        actionsBots.type(userName, username);
        actionsBots.type(password, pass);
        actionsBots.click(loginBtn);

        return this;

    }

    // Validations
    @Step("Validate that user is logged in and redirected to the expected URL: {expectedUrl}")
    public HomePage isLoggedin(String expectedUrl) {
        Assert.assertEquals(driver.getCurrentUrl(), expectedUrl);
        try {
            driver.switchTo().alert().accept();
        } catch (Exception e) {
            System.out.println(e);
        }
        return new HomePage(driver);
    }


}
