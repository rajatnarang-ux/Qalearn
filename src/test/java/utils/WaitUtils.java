package utils;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class WaitUtils {

    WebDriver driver;

    public WaitUtils(WebDriver driver)
    {

        this.driver = driver;
    }

    public WebElement waitForElement(By locator)
    {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator));
    }
}
