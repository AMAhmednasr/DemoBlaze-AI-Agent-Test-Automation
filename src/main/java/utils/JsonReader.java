package utils;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class JsonReader {

    private static final Logger LOGGER = LoggerFactory.getLogger(JsonReader.class);
    private static final String TEST_DATA_PATH = "src/test/java/TestData/";

    private Object jsonData;

    public JsonReader(String jsonFileName) {
        String fileName = jsonFileName.toLowerCase().endsWith(".json")
                ? jsonFileName
                : jsonFileName + ".json";

        File file = new File(TEST_DATA_PATH + fileName);
        if (!file.isFile()) {
            file = new File(fileName);
        }

        if (!file.isFile()) {
            throw new IllegalArgumentException("JSON test data file not found: " + fileName);
        }

        try (FileReader reader = new FileReader(file)) {
            jsonData = new JSONParser().parse(reader);
            LOGGER.info("Loaded JSON test data from {}", file.getPath());
        } catch (IOException | ParseException e) {
            LOGGER.error("Failed to read JSON test data file: {}", file.getPath(), e);
            throw new IllegalArgumentException("Malformed or unreadable JSON test data file: " + fileName, e);
        }
    }

    public String getJsonData(String key) {
        if (!(jsonData instanceof JSONObject object)) {
            throw new IllegalArgumentException("Expected a JSON object but found another JSON root type");
        }

        Object value = object.get(key);
        if (value == null) {
            throw new IllegalArgumentException("Required JSON key not found: " + key);
        }
        return value.toString();
    }

    public JSONArray getJsonArray(String key) {
        if (!(jsonData instanceof JSONObject object)) {
            throw new IllegalArgumentException("Expected a JSON object containing array key: " + key);
        }

        Object value = object.get(key);
        if (!(value instanceof JSONArray array)) {
            throw new IllegalArgumentException("Required JSON array not found or invalid: " + key);
        }
        return array;
    }

    public JSONArray getJsonArray() {
        if (!(jsonData instanceof JSONArray array)) {
            throw new IllegalArgumentException("Expected a JSON array root");
        }
        return array;
    }
}