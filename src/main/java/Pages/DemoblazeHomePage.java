package Pages;

import bots.ActionsBots;
import bots.WaitBot;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class DemoblazeHomePage {

    private final WebDriver driver;
    private final ActionsBots actionsBots;
    private final WaitBot waitBot;

    private final By productContainer = By.id("tbodyid");
    private final By phoneCategory = By.linkText("Phones");
    private final By laptopCategory = By.linkText("Laptops");
    private final By monitorCategory = By.linkText("Monitors");
    private final By cartLink = By.id("cartur");

    public DemoblazeHomePage(WebDriver driver) {
        this.driver = driver;
        this.actionsBots = new ActionsBots(driver);
        this.waitBot = new WaitBot(driver);
    }

    public void verifyListingLoaded() {
        waitBot.visible(productContainer);
    }

    public DemoblazeProductPage openProduct(String productName) {
        actionsBots.click(By.linkText(productName));
        return new DemoblazeProductPage(driver);
    }

    public DemoblazeHomePage selectPhones() {
        actionsBots.click(phoneCategory);
        waitBot.visible(productContainer);
        return this;
    }

    public DemoblazeHomePage selectLaptops() {
        actionsBots.click(laptopCategory);
        waitBot.visible(productContainer);
        return this;
    }

    public DemoblazeHomePage selectMonitors() {
        actionsBots.click(monitorCategory);
        waitBot.visible(productContainer);
        return this;
    }

    public boolean hasVisibleProduct(String productName) {
        List<WebElement> productLinks = driver.findElements(By.cssSelector("#tbodyid .hrefch"));
        return productLinks.stream().anyMatch(link -> link.getText().trim().equals(productName));
    }

    public boolean hasSearchControl() {
        return !driver.findElements(By.cssSelector("input[type='search'], input[name*='search'], input[placeholder*='search']")).isEmpty();
    }

    public DemoblazeCartPage openCart() {
        actionsBots.click(cartLink);
        return new DemoblazeCartPage(driver);
    }

    public DemoblazeHomePage openHome() {
        actionsBots.click(By.linkText("Home"));
        waitBot.visible(productContainer);
        return this;
    }
}
