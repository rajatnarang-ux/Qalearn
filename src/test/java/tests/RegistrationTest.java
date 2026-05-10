package tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.RegistrationPage;
import utils.ExcelUtils;

public class RegistrationTest extends BaseTest {

    @DataProvider(name = "registerData")

    public Object[][] getData() {

        return ExcelUtils.getRegistrationData();
    }

    @Test(dataProvider = "registerData")

    public void verifyRegistration(
            String name,
            String email) {

        driver.get(
        "https://automationexercise.com/login");

        RegistrationPage register =
                new RegistrationPage(driver);

        register.registerUser(name, email);

        System.out.println(
                "Registration Attempted");
    }
}