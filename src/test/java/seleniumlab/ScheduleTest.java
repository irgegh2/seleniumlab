package seleniumlab;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import seleniumlab.pages.GroupSchedulePage;
import seleniumlab.pages.ScheduleDirectoryPage;
import seleniumlab.pages.UniversityHomePage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ScheduleTest extends BrowserTest {
    @Test
    @DisplayName("6. Найти расписание группы и проверить подсветку текущего дня")
    void opensGroupScheduleAndHighlightsToday() {
        String group = System.getProperty("schedule.group", "251-672").strip();
        assertFalse(group.isEmpty(), "Укажи непустой номер группы в -Dschedule.group.");

        UniversityHomePage home = new UniversityHomePage(driver, wait);
        home.open();
        ScheduleDirectoryPage directory = home.openScheduleDirectory();
        GroupSchedulePage schedule = directory.openClassSchedule();

        schedule.searchForGroup(group);
        assertEquals(List.of(group), schedule.foundGroups(), "В поиске должна остаться только заданная группа.");
        schedule.openGroup(group);

        String expectedDay = LocalDate.now(ZoneId.of("Europe/Moscow")).getDayOfWeek()
                .getDisplayName(TextStyle.FULL, Locale.forLanguageTag("ru"));
        assertEquals(1, schedule.highlightedDayCount(), "У группы " + group + " должен быть выделен день «"
                + expectedDay + "».");

        String actualDay = schedule.highlightedDayName();
        assertTrue(expectedDay.equalsIgnoreCase(actualDay), "Выделен «" + actualDay + "», ожидался «"
                + expectedDay + "».");
        assertEquals("#e2ffd9", schedule.highlightedDayColor());
    }
}
