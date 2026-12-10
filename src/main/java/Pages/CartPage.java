package Pages;

import bots.ActionsBots;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class CartPage {

    private final ActionsBots actionsBots;

    private final By itemName = By.cssSelector("[data-test='inventory-item-name']");
    private final By itemQuantity = By.cssSelector("[data-test='item-quantity']");
    private final By itemPrice = By.cssSelector("[data-test='inventory-item-price']");

    public CartPage(WebDriver driver) {
        this.actionsBots = new ActionsBots(driver);
    }

    public CartPage verifyItem(String expectedName, String expectedQuantity, String expectedPrice) {
        Assert.assertEquals(actionsBots.getText(itemName), expectedName);
        Assert.assertEquals(actionsBots.getText(itemQuantity), expectedQuantity);
        Assert.assertEquals(actionsBots.getText(itemPrice), expectedPrice);
        return this;
    }
}
