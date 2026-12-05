package seleniumlab.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class LoginPage extends BasePage {
    private static final String URL = "https://the-internet.herokuapp.com/login";
    private static final By USERNAME = By.id("username");
    private static final By PASSWORD = By.id("password");
    private static final By LOGIN_BUTTON = By.cssSelector("#login button[type='submit']");
    private static final By MESSAGE = By.id("flash");

    public LoginPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void open() {
        driver.get(URL);
    }

    public void submitCredentials(String username, String password) {
        visible(USERNAME).sendKeys(username);
        visible(PASSWORD).sendKeys(password);
        clickable(LOGIN_BUTTON).click();
    }

    public SecureAreaPage loginAs(String username, String password) {
        submitCredentials(username, password);
        return new SecureAreaPage(driver, wait);
    }

    public String message() {
        return visible(MESSAGE).getText();
    }

    public boolean hasErrorMessage() {
        return visible(MESSAGE).getDomAttribute("class").contains("error");
    }
}
