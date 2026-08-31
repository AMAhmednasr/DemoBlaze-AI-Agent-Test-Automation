package Pages;

import bots.ActionsBots;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;


public class HomePage {

    // Variables

    WebDriver driver;
    private ActionsBots actionsBots;

    // Locators

    private final By addToCartButton = By.id("add-to-cart-sauce-labs-backpack");
    private final By cartIcom = By.cssSelector(".shopping_cart_badge");
    // Constructor

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.actionsBots = new ActionsBots(driver);
    }

    //Actions

    public HomePage addToCart() {
        actionsBots.click(addToCartButton);
        return this;
    }

    // Validations


    public HomePage validateCreation() {
        String cartIconText = actionsBots.getText(cartIcom);
        Assert.assertEquals(cartIconText, "1");
        return this;
    }

    public HomePage acceptAlert() {
        actionsBots.acceptAlert();
        return this;
    }

}

