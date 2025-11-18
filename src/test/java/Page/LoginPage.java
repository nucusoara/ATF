package Page;

import lombok.Getter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

@Getter
public class LoginPage extends AbstractPage{
    @FindBy(name = "username")
    private WebElement usernameField;

    @FindBy(name = "password")
    private WebElement passwordField;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement submitButton;

    @FindBy(xpath = "//p[text()='invalid credentials']")
    private WebElement invalidCredentials;

//    @FindBy(xpath = "//h5[@class='oxd text oxd text--h5 orangehrm-login-title']") // inca o varianta de path
    @FindBy(xpath = "//h5[text()='Login']")
    private WebElement loginLogo;

    @FindBy(xpath = "//div[@class='orangehrm-login-footer-sm']//[a2]")
    private WebElement fbLink;

    @FindBy(xpath = "input[@type='text' and @name='email']")
    private WebElement fbEmail;

    public LoginPage (WebDriver driver)
    {
        super(driver);
    }
}
