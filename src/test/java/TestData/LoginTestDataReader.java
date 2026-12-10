package TestData;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import utils.JsonReader;

public class LoginTestDataReader {

    private LoginTestDataReader() {
    }

    public static LoginTestData getScenario(String scenarioName) {
        JSONArray scenarios = new JsonReader("login-data").getJsonArray("loginScenarios");

        for (Object item : scenarios) {
            if (!(item instanceof JSONObject scenario)) {
                throw new IllegalArgumentException("Each login scenario must be a JSON object");
            }

            String name = requiredText(scenario, "scenarioName");
            if (scenarioName.equals(name)) {
                return new LoginTestData(
                        name,
                        requiredText(scenario, "username"),
                        requiredText(scenario, "password"),
                        requiredText(scenario, "expectedResult"),
                        optionalText(scenario, "expectedUrl"),
                        optionalText(scenario, "expectedError")
                );
            }
        }

        throw new IllegalArgumentException("Login scenario not found: " + scenarioName);
    }

    private static String requiredText(JSONObject object, String key) {
        Object value = object.get(key);
        if (value == null || value.toString().isBlank()) {
            throw new IllegalArgumentException("Required login data field missing: " + key);
        }
        return value.toString();
    }

    private static String optionalText(JSONObject object, String key) {
        Object value = object.get(key);
        return value == null ? "" : value.toString();
    }
}
