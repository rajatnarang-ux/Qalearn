package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import org.testng.annotations.*;

public class BaseTest {

    public WebDriver driver;

    @Parameters({
        "browser",
        "url"
    })

    @BeforeMethod

    public void setup(
    String browser,
    String url){

        // CHROME

        if(browser.equalsIgnoreCase(
        "chrome")){

            driver =
            new ChromeDriver();
        }

        // EDGE

        else if(browser.equalsIgnoreCase(
        "edge")){

            driver =
            new EdgeDriver();
        }

        driver.manage().window()
        .maximize();

        driver.manage().timeouts()
        .implicitlyWait(
        Duration.ofSeconds(10));

        driver.get(url);

        System.out.println(
        "Browser : " + browser);

        System.out.println(
        "URL : " + url);
    }

    @AfterMethod

    public void tearDown(){

        driver.quit();
    }
}