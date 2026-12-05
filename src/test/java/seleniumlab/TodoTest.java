package seleniumlab;

import java.util.Objects;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TodoTest extends BrowserTest {
    private static final By STATUS = By.cssSelector("header p span");
    private static final By CHECKBOXES = By.cssSelector(".todo-item input[type='checkbox']");
    private static final String COMPLETE = "All tasks completed! Great work!";

    @Test
    @DisplayName("1. Отметить пять задач и добавить шестую")
    void completesAndAddsTasks() {
        String page = Objects.requireNonNull(getClass().getResource("/sample-to-do-app.html")).toExternalForm();
        driver.get(page);

        assertEquals("Sample To-Do App", visible(By.tagName("h1")).getText());
        wait.until(ExpectedConditions.numberOfElementsToBe(CHECKBOXES, 5));
        checkStatus("You have 5 of 5 tasks remaining.");

        for (int i = 1; i <= 5; i++) {
            checkTaskState(i, false);
            clickable(By.name("li" + i)).click();
            checkTaskState(i, true);
            if (i < 5) {
                checkStatus("You have " + (5 - i) + " of 5 tasks remaining.");
            } else {
                checkCompletedStatus();
            }
        }

        String newTask = "Write Selenium tests";
        visible(By.id("sampletodotext")).sendKeys(newTask);
        clickable(By.id("addbutton")).click();
        wait.until(ExpectedConditions.numberOfElementsToBe(CHECKBOXES, 6));
        assertEquals(newTask, visible(taskLabel(6)).getText());
        checkTaskState(6, false);
        checkStatus("You have 1 of 6 tasks remaining.");

        clickable(By.name("li6")).click();
        checkTaskState(6, true);
        checkCompletedStatus();
    }

    private By taskLabel(int number) {
        return By.cssSelector(".todo-item input[name='li" + number + "'] + span");
    }

    private void checkTaskState(int number, boolean completed) {
        WebElement checkbox = visible(By.name("li" + number));
        WebElement label = visible(taskLabel(number));
        assertEquals(completed, checkbox.isSelected(), "Состояние флажка у задачи " + number);
        assertEquals(completed, label.getCssValue("text-decoration-line").contains("line-through"),
                "Зачёркивание текста задачи " + number);
    }

    private void checkStatus(String expected) {
        wait.until(ExpectedConditions.textToBe(STATUS, expected));
        assertEquals(expected, visible(STATUS).getText());
    }

    private void checkCompletedStatus() {
        checkStatus(COMPLETE);
        assertEquals("#22c55e", Color.fromString(visible(STATUS).getCssValue("color")).asHex());
    }
}
