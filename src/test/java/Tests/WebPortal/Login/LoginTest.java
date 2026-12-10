package Tests.WebPortal.Login;

import Pages.LoginPage;
import TestData.LoginTestData;
import TestData.LoginTestDataReader;
import drivers.WebDriverFactory;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.qameta.allure.Step;
import io.qameta.allure.testng.Tag;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest {

    private WebDriver driver;

    @Test
    @Description("Verify that user can login with valid credentials")
    @Tag("validLogin")
    @Severity(SeverityLevel.CRITICAL)
    @Epic("Web Portal")
    @Feature("Login Feature")
    @Story("Valid Login Test Cases")
    public void validLogin() {
        LoginTestData data = LoginTestDataReader.getScenario("validLogin");
        Allure.getLifecycle().updateTestCase(testResult -> testResult.setName(data.scenarioName()));

        new LoginPage(driver)
                .login(data.username(), data.password())
                .isLoggedin(data.expectedUrl());
    }

    @Test
    @Epic("Web Portal")
    @Feature("Login Feature")
    @Story("Invalid Login Test Cases")
    public void inValidLogin() {
        LoginTestData data = LoginTestDataReader.getScenario("invalidLogin");
        Allure.getLifecycle().updateTestCase(testResult -> testResult.setName(data.scenarioName()));

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(data.username(), data.password());

        Assert.assertEquals(loginPage.getErrorMessage(), data.expectedError());
    }

    @Step("Setup the driver and navigate to the login page")
    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        driver = WebDriverFactory.initDriver("chrome");
        driver.get("https://www.saucedemo.com/");
    }

    @Step("Tear down the driver after test execution")
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        WebDriverFactory.quitDriver();
    }
}
