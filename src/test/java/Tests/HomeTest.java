package Tests;

import Pages.LoginPage;
import TestData.LoginTestData;
import TestData.LoginTestDataReader;
import drivers.WebDriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HomeTest {

    private WebDriver driver;
    private LoginTestData loginData;

    @Test
    public void loginAddProductAndVerifyCartTC() {
        new LoginPage(driver)
                .login(loginData.username(), loginData.password())
                .isLoggedin(loginData.expectedUrl())
                .addToCart()
                .validateCreation()
                .openCart()
                .verifyItem("Sauce Labs Backpack", "1", "$29.99");
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        loginData = LoginTestDataReader.getScenario("validLogin");
        driver = WebDriverFactory.initDriver("chrome");
        driver.get("https://www.saucedemo.com/");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        WebDriverFactory.quitDriver();
    }
}
