package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.*;

public class RegistrationPage
{

    WebDriver driver;

    public RegistrationPage(WebDriver driver) 
    {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    @FindBy(name = "name")
    WebElement nameField;

    @FindBy(xpath = "//input[@data-qa='signup-email']")
    WebElement emailField;

    @FindBy(xpath = "//button[@data-qa='signup-button']")
    WebElement signupButton;

    public void registerUser(
            String name,
            String email) {

        nameField.sendKeys(name);

        emailField.sendKeys(email);

        signupButton.click();
    }
}