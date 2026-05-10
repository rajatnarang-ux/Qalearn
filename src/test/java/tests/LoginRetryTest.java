package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utils.ConfigReader;
import utils.RetryAnalyzer;

public class LoginRetryTest extends BaseTest {

    @Test(
    retryAnalyzer = RetryAnalyzer.class
    )

    public void invalidLoginRetryTest() {

        driver.get(
        ConfigReader.get("domain.url"));

        LoginPage login =
                new LoginPage(driver);

        // Correct Username

        String username =
                ConfigReader.get("user.email");

        // Wrong Password

        String wrongPassword =
                "wrongpassword";

        login.login(
                username,
                wrongPassword);

        System.out.println(
        "Invalid Login Attempt");

        // Force Fail

        Assert.assertTrue(false);
    }
}