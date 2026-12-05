package seleniumlab.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class GroupSchedulePage extends BasePage {
    private static final By SEARCH_FIELD = By.cssSelector(".header-search input.groups:not(.input-dpo)");
    private static final By GROUP_RESULTS = By.cssSelector(".found-groups .group");
    private static final By DAY = By.cssSelector(".schedule .schedule-day");
    private static final By TODAY = By.cssSelector(".schedule .schedule-day_today");
    private static final By DAY_TITLE = By.className("schedule-day__title");

    GroupSchedulePage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void searchForGroup(String group) {
        WebElement search = visible(SEARCH_FIELD);
        search.clear();
        search.sendKeys(group);
        visible(By.id(group));
    }

    public List<String> foundGroups() {
        return driver.findElements(GROUP_RESULTS).stream()
                .filter(WebElement::isDisplayed)
                .map(WebElement::getText)
                .toList();
    }

    public void openGroup(String group) {
        clickable(By.id(group)).click();
        wait.until(ExpectedConditions.titleIs("Расписание " + group));
        visible(DAY);
    }

    public long highlightedDayCount() {
        return driver.findElements(TODAY).stream().filter(WebElement::isDisplayed).count();
    }

    public String highlightedDayName() {
        return visible(TODAY).findElement(DAY_TITLE).getText();
    }

    public String highlightedDayColor() {
        return Color.fromString(visible(TODAY).getCssValue("background-color")).asHex();
    }
}
