package Pages;

import bots.ActionsBots;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class HomePage {

    private static final Logger LOGGER = LoggerFactory.getLogger(HomePage.class);

    // Variables

    WebDriver driver;
    private ActionsBots actionsBots;

    // Locators

    private final By addToCartButton = By.id("add-to-cart-sauce-labs-backpack");
    private final By cartIcom = By.cssSelector(".shopping_cart_badge");
    private final By cartLink = By.cssSelector("[data-test='shopping-cart-link']");
    // Constructor

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.actionsBots = new ActionsBots(driver);
    }

    //Actions

    public HomePage addToCart() {
        LOGGER.info("Adding backpack to cart");
        actionsBots.click(addToCartButton);
        return this;
    }

    // Validations


    public HomePage validateCreation() {
        String cartIconText = actionsBots.getText(cartIcom);
        LOGGER.debug("Cart badge value: {}", cartIconText);
        Assert.assertEquals(cartIconText, "1");
        return this;
    }

    public CartPage openCart() {
        actionsBots.click(cartLink);
        return new CartPage(driver);
    }

    public HomePage acceptAlert() {
        actionsBots.acceptAlert();
        return this;
    }

}

