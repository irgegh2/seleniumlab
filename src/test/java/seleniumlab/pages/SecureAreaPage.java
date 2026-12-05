package seleniumlab.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class SecureAreaPage extends BasePage {
    private static final By HEADING = By.cssSelector("#content h2");
    private static final By MESSAGE = By.id("flash");

    SecureAreaPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public String heading() {
        return visible(HEADING).getText();
    }

    public String message() {
        return visible(MESSAGE).getText();
    }

    public boolean hasSuccessMessage() {
        return visible(MESSAGE).getDomAttribute("class").contains("success");
    }
}
