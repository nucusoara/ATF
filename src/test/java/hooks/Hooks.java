package hooks;

import Util.Singleton;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import stepDefinition.AbstractStepDef;

import static Actions.Action.takeScreenshot;
//Acest cod definește o clasă numită Hooks în Java, care utilizează adnotările Cucumber
// (@Before, @After, @AfterStep) pentru a gestiona ciclul de viață al testelor de automatizare.
//Clasele de tip "Hooks" sunt esențiale în proiectele Cucumber,
// deoarece rulează automat anumite porțiuni de cod înainte sau după fiecare scenariu sau pas (step) specific
//Clasa Hooks acționează ca un orchestrator pentru testele UI:
//        Deschide browserul și îl maximizează înainte de test.
//        Face o captură de ecran după fiecare acțiune/pas.
//        Închide browserul după ce testul este complet.


        public class Hooks extends AbstractStepDef {

//    Inițializează un logger (folosind Log4j) pentru a înregistra evenimente în timpul execuției testelor.
    private static final Logger log = LogManager.getLogger(Hooks.class);
//    Rulează înainte de execuția fiecărui scenariu marcat cu @UI.
    @Before("@UI")
    public void beforeUITest(){
        driver = Singleton.getDriver();
        driver.manage().window().maximize();
    }
    @After("@UI")
    public void afterUITest(){
        Singleton.closeDriver();
    }
    @AfterStep("@UI")
    public void takeScreenShot(Scenario scenario){
        log.info("take a screenshot before steps");
        takeScreenshot(scenario, driver);
    }
}
