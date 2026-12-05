package seleniumlab.pages;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    BasePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement clickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected BrowserDialog waitForDialog() {
        return new BrowserDialog(wait.until(ExpectedConditions.alertIsPresent()));
    }

    protected void switchToNewTab(Set<String> previousTabs) {
        wait.until(ExpectedConditions.numberOfWindowsToBe(previousTabs.size() + 1));
        for (String handle : driver.getWindowHandles()) {
            if (!previousTabs.contains(handle)) {
                driver.switchTo().window(handle);
                return;
            }
        }
        throw new IllegalStateException("Браузер не открыл новую вкладку.");
    }
}
