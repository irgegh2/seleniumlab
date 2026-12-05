package seleniumlab.pages;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class ScheduleDirectoryPage extends BasePage {
    private static final By SCHEDULE_LINK = By.xpath(
            "//*[contains(@class,'entry-step__title') and normalize-space(.)='Расписание занятий']"
            + "/..//a[normalize-space(.)='Смотрите на сайте']");

    ScheduleDirectoryPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public GroupSchedulePage openClassSchedule() {
        Set<String> tabs = driver.getWindowHandles();
        clickable(SCHEDULE_LINK).click();
        switchToNewTab(tabs);
        return new GroupSchedulePage(driver, wait);
    }
}
