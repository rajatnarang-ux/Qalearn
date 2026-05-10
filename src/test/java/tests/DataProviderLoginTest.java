package tests; 
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert; import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod; import org.testng.annotations.DataProvider;
import org.testng.annotations.Test; public class DataProviderLoginTest

{
	WebDriver driver; // ====================================== // BEFORE METHOD // ====================================== 
	@BeforeMethod 
	public void setup()
	{ driver = new ChromeDriver(); driver.manage().window().maximize(); driver.manage().timeouts() .implicitlyWait( Duration.ofSeconds(10)); driver.get( "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"); } // ====================================== // DATA PROVIDER // ====================================== @DataProvider(name="loginData") public Object[][] getData(){ return new Object[][]{ {"Admin", "admin123"}, {"Admin", "admin123"}, {"Admin", "admin123"} }; } // ====================================== // TEST METHOD // ====================================== @Test(dataProvider="loginData") public void loginTest( String username, String password) throws InterruptedException { System.out.println( "Username : " + username); System.out.println( "Password : " + password); driver.findElement( By.name("username")) .sendKeys(username); driver.findElement( By.name("password")) .sendKeys(password); driver.findElement( By.xpath("//button[@type='submit']")) .click(); Thread.sleep(3000); String currentUrl = driver.getCurrentUrl(); System.out.println( "Current URL : " + currentUrl); Assert.assertTrue( currentUrl.contains("dashboard")); System.out.println( "Login Successful"); } // ====================================== // AFTER METHOD // ====================================== @AfterMethod public void tearDown(){ driver.quit(); } }
}