package seleniumlab.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class DynamicLoadingPage extends BasePage {
    private static final String URL = "https://the-internet.herokuapp.com/dynamic_loading";
    private static final By EXAMPLE_TWO = By.partialLinkText("Example 2");
    private static final By START_BUTTON = By.cssSelector("#start button");
    private static final By RESULT = By.cssSelector("#finish h4");

    public DynamicLoadingPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void openSecondExample() {
        driver.get(URL);
        clickable(EXAMPLE_TWO).click();
    }

    public boolean isResultVisible() {
        return driver.findElements(RESULT).stream().anyMatch(WebElement::isDisplayed);
    }

    public void startLoading() {
        clickable(START_BUTTON).click();
    }

    public String waitForResult() {
        return visible(RESULT).getText();
    }
}
