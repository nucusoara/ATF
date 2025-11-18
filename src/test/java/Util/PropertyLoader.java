package Util;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyLoader {
//    Această linie determină locația fișierului de proprietăți care urmează să fie citit.
    private static final String PROP_FILE = AbstractLocations.PROP_FILE.getValue();
    public static String loadProperty( String name){
        String value = "";
        Properties prop = new Properties();
        try {
            prop.load(new FileInputStream(PROP_FILE));

        }catch (IOException e){
            e.printStackTrace();
        }
        if (name != null){
            value = prop.getProperty(name);
        }
        return value;
    }
}
