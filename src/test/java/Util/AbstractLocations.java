package Util;
//Clasa AbstractLocations este o colecție centralizată de referințe cheie folosite în proiectul de automatizare.
// În loc să scrie manual șiruri de caractere precum "src/test/resources/data.properties" în diverse locuri din cod,
// programatorii vor folosi expresia AbstractLocations.PROP_FILE.getValue()
public enum AbstractLocations {
//    Această constantă stochează cheia de proprietate standard utilizată de Selenium
//    pentru a specifica locația fișierului executabil al driverului Chrome (de exemplu, chromedriver.exe)
    SET_PROPERTY_CHROME("webdriver.chrome.driver"),
//    Această constantă stochează calea relativă către fișierul de configurare principal al proiectului (data.properties)
    PROP_FILE ("src/test/resources/data.properties");

    String value;

    public String getValue() {
        return value;
    }
    AbstractLocations(String value){
        this.value = value;
    }
}
