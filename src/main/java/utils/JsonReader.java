package utils;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.FileReader;

public class JsonReader {

    private JSONObject jsonData;
    private final String testDataPath = "src/test/java/TestData/";

    public JsonReader(String jsonFileName) {
        try {
            jsonData = (JSONObject) new JSONParser().parse(
                    new FileReader(testDataPath + jsonFileName + ".json")
            );
        } catch (Exception e) {
            System.out.println("Error reading JSON file: " + e.getMessage());


        }
    }

    public String getJsonData(String key) {
        return jsonData.get(key).toString();
    }
}