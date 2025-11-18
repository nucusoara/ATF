package stepDefinition;

import Page.HomePage;
import Page.LoginPage;
import Util.PropertyLoader;
import org.openqa.selenium.WebDriver;

//AbstractStepDef este un container centralizat pentru resursele esențiale ale proiectului de automatizare.
// Acesta asigură că toate definițiile pașilor de testare au acces la:
//Același browser (WebDriver).
//Obiectele care reprezintă paginile web ale aplicației.
//Setările de configurare externe (URL-uri, căi fișiere, etc.).

public class AbstractStepDef {
    protected static WebDriver driver;
   public LoginPage loginPage = new LoginPage(driver);
   public HomePage homePage = new HomePage(driver);
  //  public AdminPage adminPage = new AdminPage(driver);
    //  public AutoItPage autoItPage = new AutoItPage(driver);
    protected static String chromeDriver = PropertyLoader.loadProperty("chromeDriver");
    protected static String loginPageUrl = PropertyLoader.loadProperty("loginPageUrl");
    public static String excelFilePath = PropertyLoader.loadProperty("excelFilePath");
    public static String excelSheet = PropertyLoader.loadProperty("excelSheet");
    public static String autoItUploadFileSite = PropertyLoader.loadProperty("autoItUploadFileSite");
    public static String restAssuredBaseUrl = PropertyLoader.loadProperty("restAssuredBaseUrl");
//    public Logger log = logManager.getLogger();

}
