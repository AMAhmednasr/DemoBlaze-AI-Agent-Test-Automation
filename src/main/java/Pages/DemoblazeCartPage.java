package Pages;

import bots.ActionsBots;
import bots.WaitBot;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class DemoblazeCartPage {

    private final WebDriver driver;
    private final ActionsBots actionsBots;
    private final WaitBot waitBot;

    private final By cartRows = By.cssSelector("#tbodyid tr");
    private final By total = By.id("totalp");

    public DemoblazeCartPage(WebDriver driver) {
        this.driver = driver;
        this.actionsBots = new ActionsBots(driver);
        this.waitBot = new WaitBot(driver);
    }

    public int getRowCount() {
        return driver.findElements(cartRows).size();
    }

    public List<String> getItemNames() {
        List<String> names = new ArrayList<>();
        for (WebElement row : waitBot.customCondition("cart rows", currentDriver ->
                currentDriver.findElements(cartRows).isEmpty() ? null : currentDriver.findElements(cartRows))) {
            names.add(row.findElements(By.tagName("td")).get(1).getText().trim());
        }
        return names;
    }

    public List<Integer> getItemPrices() {
        List<Integer> prices = new ArrayList<>();
        for (WebElement row : driver.findElements(cartRows)) {
            prices.add(Integer.parseInt(row.findElements(By.tagName("td")).get(2).getText().trim()));
        }
        return prices;
    }

    public int getTotal() {
        if (driver.findElements(cartRows).isEmpty()) {
            return 0;
        }
        return Integer.parseInt(waitBot.visible(total).getText().trim());
    }

    public void removeFirstItemNamed(String productName) {
        for (WebElement row : driver.findElements(cartRows)) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            if (cells.get(1).getText().trim().equals(productName)) {
                row.findElement(By.linkText("Delete")).click();
                waitBot.customCondition("cart row removal", currentDriver ->
                        currentDriver.findElements(cartRows).stream().noneMatch(currentRow -> {
                            List<WebElement> currentCells = currentRow.findElements(By.tagName("td"));
                            return currentCells.size() > 1 && currentCells.get(1).getText().trim().equals(productName);
                        }));
                return;
            }
        }
    }

    public void removeAllItems() {
        while (!driver.findElements(cartRows).isEmpty()) {
            driver.findElements(cartRows).get(0).findElement(By.linkText("Delete")).click();
            waitBot.customCondition("cart row removal", currentDriver ->
                    currentDriver.findElements(cartRows).size() < 1);
        }
    }

    public boolean hasQuantityControl() {
        return !driver.findElements(By.cssSelector("input[type='number'], select[name*='quantity'], [data-test*='quantity']")).isEmpty();
    }
}
