package Util;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import stepDefinition.AbstractStepDef;

import static Util.AbstractLocations.SET_PROPERTY_CHROME;

//Acest cod implementează modelul de design software Singleton pentru instanța WebDriver (browserul Selenium).
//Scopul modelului Singleton este de a se asigura că există o singură instanță a unei clase (în acest caz,
// o singură fereastră de browser Chrome deschisă) care rulează pe parcursul întregii execuții a testelor și
// de a oferi un punct global de acces la acea instanță.
public class Singleton extends AbstractStepDef {
//    asigură că driverul este creat o singură dată, doar atunci când este necesar.
    private static WebDriver driver = null;
    public static WebDriver getDriver(){
//        Verifică dacă instanța driverului a fost deja creată
        if (driver == null) {
            System.setProperty(String.valueOf(SET_PROPERTY_CHROME), chromeDriver);
            driver = new ChromeDriver();
       }
        return driver;
    }
    public static void closeDriver(){
        if(driver!=null){
            driver.close();
            driver.quit();
            driver = null;
        }
    }
}

//        Clasa Singleton se asigură că testele de automatizare folosesc un singur browser Chrome pe sesiune,
//        gestionând deschiderea și închiderea acestuia într-un mod eficient și controlat.


