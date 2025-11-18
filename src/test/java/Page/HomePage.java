package Page;

import lombok.Getter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

@Getter
public class HomePage extends AbstractPage{
//    @FindBy(name = "username")
//    private WebElement usernameField;
//
//    @FindBy(name = "password")
//    private WebElement passwordField;

    @FindBy(xpath = "//h6 [text()='Dashboard']")
    private WebElement dashboardSign;

    @FindBy(xpath = "//img [@alt='client brand banner']")
    private WebElement logoHomePage;



    public HomePage(WebDriver driver)
    {
        super(driver);
    }
}
