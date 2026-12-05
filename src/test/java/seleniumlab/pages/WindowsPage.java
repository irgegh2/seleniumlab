package seleniumlab.pages;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class WindowsPage extends BasePage {
    private static final String URL = "https://the-internet.herokuapp.com/windows";
    private static final By OPEN_WINDOW = By.linkText("Click Here");
    private static final By HEADING = By.cssSelector("#content h3");

    public WindowsPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void open() {
        driver.get(URL);
    }

    public Set<String> tabHandles() {
        return driver.getWindowHandles();
    }

    public NewWindowPage openNewWindow() {
        String original = driver.getWindowHandle();
        Set<String> previousTabs = tabHandles();
        clickable(OPEN_WINDOW).click();
        switchToNewTab(previousTabs);
        return new NewWindowPage(driver, wait, original);
    }

    public String heading() {
        return visible(HEADING).getText();
    }
}
