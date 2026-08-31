package bots;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ActionsBots {

    private final WebDriver driver;
    private final WaitBot waitBot;

    public ActionsBots(WebDriver driver) {
        this.driver = driver;
        this.waitBot = new WaitBot(driver);
    }

    // Click
    public void click(By locator) {

        WebElement element = waitBot.fluentWait()
                .until(ExpectedConditions.elementToBeClickable(locator));

        new Actions(driver)
                .scrollToElement(element)
                .perform();

        element.click();
    }

    // Type
    public void type(By locator, String text) {

        WebElement element = waitBot.fluentWait()
                .until(ExpectedConditions.visibilityOfElementLocated(locator));

        new Actions(driver)
                .scrollToElement(element)
                .perform();

        element.clear();
        element.sendKeys(text);
    }

    // Get Text
    public String getText(By locator) {

        WebElement element = waitBot.fluentWait()
                .until(ExpectedConditions.visibilityOfElementLocated(locator));

        new Actions(driver)
                .scrollToElement(element)
                .perform();

        return element.getText();
    }

    // Accept Alert

    public void acceptAlert() {
        Alert alert = waitBot.fluentWait().until(ExpectedConditions.alertIsPresent());
        alert.accept();
    }


}