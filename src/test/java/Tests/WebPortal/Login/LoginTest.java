package Tests.WebPortal.Login;

import Pages.LoginPage;
import drivers.WebDriverFactory;
import io.qameta.allure.*;
import io.qameta.allure.testng.Tag;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.PropertyReader;


public class LoginTest {
// Variables

    WebDriver driver;

    // to set name for TC in Testng I should use allure API like - Allure.getLifecycle().updateTestCase(testResult -> testResult.setName("Valid Login Test"));

    // Tests
    @Test
    @Description("Verify that user can login with valid credentials")
    @Tag("validLogin")
    @Owner("Ahmed Abdelmoneim")
    @Severity(SeverityLevel.CRITICAL)
    @Link("www.confluence.jira.com/login")
    @TmsLink("dev.azure.com/PSCDEVORG/Qiyas-Product/_workitems/edit/10167/")
    @Issue("dev.azure.com/PSCDEVORG/Qiyas-Product/_workitems/edit/10157/")
    public void validLogin() {
        Allure.getLifecycle().updateTestCase(testResult -> testResult.setName("Valid Login Test"));
        new LoginPage(driver).
                login(PropertyReader.getProperty("validUsername"), PropertyReader.getProperty("validPassword"))
                .isLoggedin("https://www.saucedemo.com/inventory.html");
    }

    // Behaviroal - based hireraricy
    @Epic("Web Porrtal")
    @Feature("Login Feature")
    @Story("Invalid Test Cases")
    @Test
    public void inValidLogin() {
        new LoginPage(driver).
                login(PropertyReader.getProperty("validUsername"), PropertyReader.getProperty("validPassword"))
                .isLoggedin("https://www.saucedemo.com/");
    }


    // Configuration
    @Step("Setup the driver and navigate to the login page")
    @BeforeMethod(alwaysRun = true)
    public void setUp() {

        driver = WebDriverFactory.initDriver("chrome");
        driver.get("https://www.saucedemo.com/");

    }

    @Step("Tear down the driver after test execution")
    @AfterMethod
    public void tearDown() {
        WebDriverFactory.quitDriver();
    }


}
