package Pages;

import bots.ActionsBots;
import bots.WaitBot;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginPage {

    private final WebDriver driver;
    private final ActionsBots actionsBots;
    private final WaitBot waitBot;

    private final By userName = By.id("user-name");
    private final By password = By.id("password");
    private final By loginBtn = By.id("login-button");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.actionsBots = new ActionsBots(driver);
        this.waitBot = new WaitBot(driver);
    }

    @Step("Login to web portal with username: {username}")
    public LoginPage login(String username, String pass) {
        actionsBots.type(userName, username);
        actionsBots.type(password, pass);
        actionsBots.click(loginBtn);
        return this;
    }

    @Step("Validate that user is logged in and redirected to the expected URL: {expectedUrl}")
    public HomePage isLoggedin(String expectedUrl) {
        waitBot.customCondition(
                "expected login URL",
                currentDriver -> expectedUrl.equals(currentDriver.getCurrentUrl())
        );
        Assert.assertEquals(driver.getCurrentUrl(), expectedUrl);
        return new HomePage(driver);
    }

    public String getErrorMessage() {
        return actionsBots.getText(errorMessage);
    }
}
