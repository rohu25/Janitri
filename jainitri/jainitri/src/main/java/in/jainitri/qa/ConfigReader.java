package in.jainitri.qa;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static final Properties properties = new Properties();
    private static final String DEFAULT_PATH = "src/test/resources/config.properties";
    private static boolean loaded = false;

    // Load default properties file
    static {
        load(DEFAULT_PATH);
    }

    // Load properties from a given path
    public static synchronized void load(String path) {
        if (!loaded || !DEFAULT_PATH.equals(path)) {
            try (FileInputStream fis = new FileInputStream(path)) {
                properties.clear();
                properties.load(fis);
                loaded = true;
            } catch (IOException e) {
                throw new RuntimeException("Failed to load properties file: " + path, e);
            }
        }
    }

    // Get property value by key
    public static String get(String key) {
        return properties.getProperty(key);
    }
}
