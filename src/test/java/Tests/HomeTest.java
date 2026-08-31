package Tests;

import Pages.LoginPage;
import drivers.WebDriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.JsonReader;

public class HomeTest {

    WebDriver driver;
    JsonReader jsonReader;

    // Tests
    @Test
    public void addToCartTC() {
        new LoginPage(driver).
                login(jsonReader.getJsonData("UserName"), jsonReader.getJsonData("Password"))
                .isLoggedin("https://www.saucedemo.com/inventory.html")
                .addToCart()
                .validateCreation();
    }

    // Configuration

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        jsonReader = new JsonReader("login-Data");
        driver = WebDriverFactory.initDriver("chrome");
        driver.get("https://www.saucedemo.com/");

    }

    @AfterMethod
    public void tearDown() {
        WebDriverFactory.quitDriver();
    }

}
