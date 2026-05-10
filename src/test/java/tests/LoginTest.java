package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginTest extends BaseTest {

    @Test
    public void verifyLogin() {

        // Create object of LoginPage
        LoginPage login = new LoginPage(driver);

        // Login using data from config.properties
        login.login(
                ConfigReader.get("username"),
                ConfigReader.get("password"));

        // Validation using Assertion
        String actualUrl = driver.getCurrentUrl();

        // Check dashboard present in URL
        Assert.assertTrue(actualUrl.contains("dashboard"));

        System.out.println("Login Successful");
    }
}