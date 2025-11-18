package Util;

import java.util.HashMap;
import java.util.Map;

//implementează un mecanism de stocare temporară și partajare a datelor pe durata unui singur scenariu de testare Cucumber.
public class ScenarioContext {
    private static final Map<DataKeys, Object> storage = new HashMap<>();
    public ScenarioContext(){

    }
        public static void saveData(DataKeys key, Object value){
            storage.put(key, value);
    }
    public static Object getData(DataKeys key){
        return storage.get(key);
    }
}

