package seleniumlab;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ScheduleTest extends BrowserTest {
    private static final String SITE = "https://mospolytech.ru/";
    private static final By SCHEDULE_MENU = By.cssSelector("a.user-nav__item-link[title='Расписание']");
    private static final By SCHEDULE_LINK = By.xpath(
            "//*[contains(@class,'entry-step__title') and normalize-space(.)='Расписание занятий']"
            + "/..//a[normalize-space(.)='Смотрите на сайте']");
    private static final By SEARCH_FIELD = By.cssSelector(".header-search input.groups:not(.input-dpo)");
    private static final By GROUP_RESULTS = By.cssSelector(".found-groups .group");
    private static final By DAY = By.cssSelector(".schedule .schedule-day");
    private static final By TODAY = By.cssSelector(".schedule .schedule-day_today");

    @Test
    @DisplayName("6. Найти расписание группы и проверить подсветку текущего дня")
    void opensGroupScheduleAndHighlightsToday() {
        String group = System.getProperty("schedule.group", "251-336").strip();
        assertTrue(!group.isEmpty(), "Укажи непустой номер группы в -Dschedule.group.");

        driver.get(SITE);
        clickable(SCHEDULE_MENU).click();
        wait.until(ExpectedConditions.urlContains("/obuchauschimsya/raspisaniya/"));

        Set<String> tabs = driver.getWindowHandles();
        clickable(SCHEDULE_LINK).click();
        switchToNewTab(tabs);

        WebElement search = visible(SEARCH_FIELD);
        search.clear();
        search.sendKeys(group);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(group)));

        List<String> groups = driver.findElements(GROUP_RESULTS).stream()
                .filter(WebElement::isDisplayed)
                .map(WebElement::getText)
                .toList();
        assertEquals(List.of(group), groups, "В поиске должна остаться только заданная группа.");

        clickable(By.id(group)).click();
        wait.until(ExpectedConditions.titleIs("Расписание " + group));
        visible(DAY);

        String expectedDay = LocalDate.now(ZoneId.of("Europe/Moscow")).getDayOfWeek()
                .getDisplayName(TextStyle.FULL, Locale.forLanguageTag("ru"));
        List<WebElement> highlightedDays = driver.findElements(TODAY).stream()
                .filter(WebElement::isDisplayed)
                .toList();
        assertEquals(1, highlightedDays.size(), "У группы " + group + " должен быть выделен день «"
                + expectedDay + "».");

        WebElement highlighted = highlightedDays.get(0);
        String actualDay = highlighted.findElement(By.className("schedule-day__title")).getText();
        assertTrue(expectedDay.equalsIgnoreCase(actualDay), "Выделен «" + actualDay + "», ожидался «"
                + expectedDay + "».");
        assertEquals("#e2ffd9", Color.fromString(highlighted.getCssValue("background-color")).asHex());
    }
}
