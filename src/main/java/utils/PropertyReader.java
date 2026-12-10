package utils;

import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.Properties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PropertyReader {

    private static final Logger LOGGER = LoggerFactory.getLogger(PropertyReader.class);
    private static final Properties properties = new Properties();

    public static void loadProperties() {

        File resourcesFolder = new File("src/main/resources");

        Collection<File> propertyFiles = FileUtils.listFiles(
                resourcesFolder,
                new String[]{"properties"},
                true
        );

        if (propertyFiles.isEmpty()) {
            throw new RuntimeException(
                    "No .properties files found in: "
                            + resourcesFolder.getAbsolutePath()
            );
        }

        for (File file : propertyFiles) {
            try {
                properties.load(FileUtils.openInputStream(file));
                LOGGER.info("Loaded properties file: {}", file.getAbsolutePath());

            } catch (IOException e) {
                throw new RuntimeException(
                        "Error loading properties file: " + file.getName(),
                        e
                );
            }
        }
    }

    public static String getProperty(String key) {

        String value = properties.getProperty(key);

        if (value == null) {
            throw new RuntimeException(
                    "Property not found: " + key
            );
        }

        return value;
    }
}