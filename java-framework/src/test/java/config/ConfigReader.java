package config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;
    static {
        try {
            String env =  System.getProperty("env", "qa");

            String filePath ="src/test/resources/config/"+ env+ ".properties";
            FileInputStream file = new FileInputStream(filePath);

            properties = new Properties();
            properties.load(file);

            System.out.println("====================================");

            System.out.println("Executing Environment : "+ properties.getProperty("environmentName"));

            System.out.println("Browser : "+ properties.getProperty("browser"));

            System.out.println("URL : "+ properties.getProperty("url"));

            System.out.println("====================================");

        } catch (IOException e) {
            throw new RuntimeException("Failed to load environment properties");
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}