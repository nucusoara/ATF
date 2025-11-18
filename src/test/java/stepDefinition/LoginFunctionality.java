package stepDefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;


import static Actions.Action.*;
import static Util.HighlightElement.highlightElement;
import static Util.WaitUntil.waitUntil;

//face legătura (pune cap la cap) între pașii scriși în limbajul Gherkin (Loghin functionality.feature) și codul de automatizare Java
public class LoginFunctionality extends AbstractStepDef{

    @Given("user insert username")
    public void insertUserName() throws InterruptedException {
        navigate(loginPageUrl, driver);
        waitUntil(6);
        sendKey(loginPage.getUsernameField(), "Admin");
    }

    @And("user insert password")
    public void insertPassword(){

        sendKey(loginPage.getPasswordField() , "admin123");

    }

    @When("user cliks on loghin button")
    public void cliksOnLoghinButton(){
        isDispalayed(loginPage.getLoginLogo());
        click(loginPage.getSubmitButton(),3);
    }

    @Then("user is redirect to homepage")
    public void redirectToHomepage(){
     waitUntil(3);
     highlightElement(homePage.getDashboardSign());
     highlightElement(homePage.getLogoHomePage());
     waitUntil(3);
        Assert.assertEquals("Dashboard", homePage.getDashboardSign().getText());
        Assert.assertTrue(homePage.getLogoHomePage().isDisplayed());
    }

    @And("user clicks on LogOut button")
    public void clicksOnLogOutButton(){

    }

    @And("insert valid username")
    public void insertValidUsername(){

    }

    @And("insert valid password")
    public void inserValidtPassword(){

    }
}
