package seleniumlab.pages;

import java.util.Objects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class TodoPage extends BasePage {
    private static final By HEADING = By.tagName("h1");
    private static final By STATUS = By.cssSelector("header p span");
    private static final By CHECKBOXES = By.cssSelector(".todo-item input[type='checkbox']");
    private static final By TASK_INPUT = By.id("sampletodotext");
    private static final By ADD_BUTTON = By.id("addbutton");

    public TodoPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void open() {
        String page = Objects.requireNonNull(TodoPage.class.getResource("/sample-to-do-app.html")).toExternalForm();
        driver.get(page);
    }

    public String heading() {
        return visible(HEADING).getText();
    }

    public void waitForTaskCount(int count) {
        wait.until(ExpectedConditions.numberOfElementsToBe(CHECKBOXES, count));
    }

    public String statusTextAfterUpdate(String expected) {
        wait.until(ExpectedConditions.textToBe(STATUS, expected));
        return visible(STATUS).getText();
    }

    public String statusColor() {
        return Color.fromString(visible(STATUS).getCssValue("color")).asHex();
    }

    public void addTask(String task) {
        visible(TASK_INPUT).sendKeys(task);
        clickable(ADD_BUTTON).click();
    }

    public void toggleTask(int number) {
        clickable(checkbox(number)).click();
    }

    public boolean isTaskChecked(int number) {
        return visible(checkbox(number)).isSelected();
    }

    public boolean isTaskCrossedOut(int number) {
        return visible(taskLabel(number)).getCssValue("text-decoration-line").contains("line-through");
    }

    public String taskText(int number) {
        return visible(taskLabel(number)).getText();
    }

    private By checkbox(int number) {
        return By.name("li" + number);
    }

    private By taskLabel(int number) {
        return By.cssSelector(".todo-item input[name='li" + number + "'] + span");
    }
}
