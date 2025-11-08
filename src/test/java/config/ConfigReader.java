package config;
import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties = new Properties();


    static {
        try {
            FileInputStream fis =new FileInputStream("src/test/resources/config.properties");
            properties.load(fis);
        } catch (Exception e){
            throw new RuntimeException("failed to load config.properties", e);
        }
    }

    /**
     * Returns the value of the specified property key.
     * @param key property key
     * @return property value or null if not found
     */
    public static String get(String key){
        return properties.getProperty(key);
    }
}
