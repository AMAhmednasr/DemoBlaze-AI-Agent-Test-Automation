package Pages;

import bots.ActionsBots;
import bots.WaitBot;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DemoblazeProductPage {

    private final WebDriver driver;
    private final ActionsBots actionsBots;
    private final WaitBot waitBot;

    private final By productName = By.cssSelector(".name");
    private final By productPrice = By.cssSelector(".price-container");
    private final By productDescription = By.id("more-information");
    private final By addToCartLink = By.linkText("Add to cart");

    public DemoblazeProductPage(WebDriver driver) {
        this.driver = driver;
        this.actionsBots = new ActionsBots(driver);
        this.waitBot = new WaitBot(driver);
    }

    public String getName() {
        return waitBot.visible(productName).getText().trim();
    }

    public String getPrice() {
        return waitBot.visible(productPrice).getText().trim();
    }

    public String getDescription() {
        return waitBot.visible(productDescription).getText().trim();
    }

    public boolean hasAddToCart() {
        return !driver.findElements(addToCartLink).isEmpty();
    }

    public void addToCart() {
        actionsBots.click(addToCartLink);
    }

    public DemoblazeCartPage openCart() {
        actionsBots.click(By.id("cartur"));
        return new DemoblazeCartPage(driver);
    }
}
