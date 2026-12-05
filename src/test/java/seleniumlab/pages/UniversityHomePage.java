package seleniumlab.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class UniversityHomePage extends BasePage {
    private static final String URL = "https://mospolytech.ru/";
    private static final By SCHEDULE_MENU = By.cssSelector("a.user-nav__item-link[title='Расписание']");

    public UniversityHomePage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void open() {
        driver.get(URL);
    }

    public ScheduleDirectoryPage openScheduleDirectory() {
        clickable(SCHEDULE_MENU).click();
        wait.until(ExpectedConditions.urlContains("/obuchauschimsya/raspisaniya/"));
        return new ScheduleDirectoryPage(driver, wait);
    }
}
