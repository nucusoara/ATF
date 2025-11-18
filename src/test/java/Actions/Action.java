package Actions;

import io.cucumber.java.Scenario;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static Util.CreationFolderIfNotExist.createDiretoryIfNotExists;

public class Action {
//    Verifică dacă un element web specific este vizibil pe ecran.
    public static void isDispalayed(WebElement element){
        element.isDisplayed();
    }
//    Introduce text într-un câmp de intrare (input field), cum ar fi un câmp de utilizator sau parolă.
//Apelează metoda sendKeys() a elementului specificat, trimițând șirul de caractere (value) ca input.
    public static void sendKey(WebElement element, String value){
        element.sendKeys(value);
    }
//    Apasă pe un element web (de exemplu, un buton, un link sau o casetă de selectare).
    public static void click(WebElement element, Integer timeToWaitInSeconds){
        try{
            Thread.sleep(timeToWaitInSeconds*1000);
            element.click();

        }catch (Exception e){
            System.out.println(e);

        }
    }
//    Navighează browserul la o adresă URL specifică
    public static void navigate(String navigateTo, WebDriver driver){
        driver.get(navigateTo);
       // driver.navigate().to(navigateTo);
       // driver.navigate().back(navigateTo);
        //driver.navigate().forward(navigateTo);
    }

//    Realizează o captură de ecran a stării curente a browserului.
    public static void takeScreenshot(Scenario scenario, WebDriver driver){
        try{
            String screenshotName=generateScreenshotName(scenario.getName());
            String directoryName= "target/screenshots/";
            createDiretoryIfNotExists(directoryName);
            File file= ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(file, new File(directoryName+screenshotName+".png"));
        }
        catch (java.lang.Exception e){
            System.out.println("Screenshot nu lucreaza "+e);

        }
    }
//    Preia numele scenariului, adaugă data și ora curente într-un format standard (yyyy-MM-dd_HH-mm-ss) și returnează șirul combinat
    private static String generateScreenshotName(String scenarioName){
        LocalDateTime currentTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
        String timestamp = currentTime.format(formatter);
        return scenarioName.replaceAll("[^a-zA-Z0-9_-]", "_")+ "_" +timestamp;
    }
}
