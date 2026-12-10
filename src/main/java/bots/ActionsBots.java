package bots;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ActionsBots {

    private static final Logger LOGGER = LoggerFactory.getLogger(ActionsBots.class);

    private final WebDriver driver;
    private final WaitBot waitBot;

    public ActionsBots(WebDriver driver) {
        this.driver = driver;
        this.waitBot = new WaitBot(driver);
    }

    public void click(By locator) {
        LOGGER.debug("Waiting to click element: {}", locator);
        WebElement element = waitBot.clickable(locator);

        new Actions(driver)
                .scrollToElement(element)
                .perform();

        element.click();
        LOGGER.info("Clicked element: {}", locator);
    }

    public void type(By locator, String text) {
        LOGGER.debug("Waiting to enter text into element: {}", locator);
        WebElement element = waitBot.visible(locator);

        new Actions(driver)
                .scrollToElement(element)
                .perform();

        element.clear();
        element.sendKeys(text);
        LOGGER.debug("Entered text into element: {}", locator);
    }

    public String getText(By locator) {
        LOGGER.debug("Waiting to read text from element: {}", locator);
        WebElement element = waitBot.visible(locator);

        new Actions(driver)
                .scrollToElement(element)
                .perform();

        String text = element.getText();
        LOGGER.debug("Read text from element: {}", locator);
        return text;
    }

    public void acceptAlert() {
        try {
            Alert alert = waitBot.untilWithContext(
                    "alert presence",
                    "browser alert",
                    driver -> ExpectedConditions.alertIsPresent().apply(driver)
            );
            alert.accept();
            LOGGER.info("Accepted browser alert");
        } catch (TimeoutException e) {
            LOGGER.error("Timed out waiting for browser alert", e);
            throw e;
        }
    }
}