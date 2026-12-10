package TestData;

import utils.JsonReader;

public class DemoblazeTestDataReader {

    private DemoblazeTestDataReader() {
    }

    public static DemoblazeTestData getData() {
        JsonReader reader = new JsonReader("demoblaze-data");
        return new DemoblazeTestData(
                reader.getJsonData("baseUrl"),
                reader.getJsonData("nokiaLumina1520"),
                reader.getJsonData("samsungGalaxyS6"),
                Integer.parseInt(reader.getJsonData("nokiaPrice")),
                Integer.parseInt(reader.getJsonData("samsungPrice"))
        );
    }
}
