package seleniumlab.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class JavaScriptAlertsPage extends BasePage {
    private static final String URL = "https://the-internet.herokuapp.com/javascript_alerts";
    private static final By ALERT_BUTTON = buttonWithText("Click for JS Alert");
    private static final By CONFIRM_BUTTON = buttonWithText("Click for JS Confirm");
    private static final By PROMPT_BUTTON = buttonWithText("Click for JS Prompt");
    private static final By RESULT = By.id("result");

    public JavaScriptAlertsPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void open() {
        driver.get(URL);
    }

    public BrowserDialog openAlert() {
        return openDialog(ALERT_BUTTON);
    }

    public BrowserDialog openConfirm() {
        return openDialog(CONFIRM_BUTTON);
    }

    public BrowserDialog openPrompt() {
        return openDialog(PROMPT_BUTTON);
    }

    public String result() {
        return visible(RESULT).getText();
    }

    private BrowserDialog openDialog(By button) {
        clickable(button).click();
        return waitForDialog();
    }

    private static By buttonWithText(String text) {
        return By.xpath("//button[normalize-space(.)='" + text + "']");
    }
}
