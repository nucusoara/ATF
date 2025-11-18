package Util;

import Page.AbstractPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

//gestionează așteptările (wait-urile) în Selenium în timpul testelor de automatizare.
// Așteptările sunt esențiale în testarea web,
// deoarece sincronizează viteza codului de testare cu viteza de încărcare a elementelor din browser.
public class WaitUntil extends AbstractPage {
    public WaitUntil(WebDriver driver) {
        super(driver);
    }
        public static void waitUntilElementIsDispLayed(WebElement element){
            WebDriverWait webDriverWeit = new WebDriverWait(driver, Duration.ofSeconds(10));
            webDriverWeit.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(element.getText())));
        }
        public static void waitUntil(long seconds){
            try{
                Thread.sleep(seconds=1000);
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        }

}


//Problemă potențială în cod: Linia Thread.sleep(seconds=1000);
// pare să aibă o eroare logică. Ar trebui să fie Thread.sleep(seconds * 1000);
// pentru a aștepta numărul de secunde dorit.
// Așa cum este scris, va aștepta întotdeauna 1000 de milisecunde (1 secundă),
// indiferent de valoarea parametrului seconds primit.