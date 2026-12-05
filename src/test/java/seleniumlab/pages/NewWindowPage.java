package seleniumlab.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class NewWindowPage extends BasePage {
    private static final By HEADING = By.tagName("h3");
    private final String originalTab;

    NewWindowPage(WebDriver driver, WebDriverWait wait, String originalTab) {
        super(driver, wait);
        this.originalTab = originalTab;
    }

    public String heading() {
        return visible(HEADING).getText();
    }

    public void closeAndReturnToOriginal() {
        driver.close();
        driver.switchTo().window(originalTab);
    }
}
