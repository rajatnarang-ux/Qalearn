package utils;

import java.io.File;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

public class ScreenshotUtil {

    public static String capture(WebDriver driver, String testName) {

        try {

            File src = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            String path = "./Screenshots/" + testName + ".png";

            FileUtils.copyFile(src, new File(path));

            return path;

        } catch (Exception e) {

            return e.getMessage();
        }
    }
}
