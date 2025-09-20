package com.nichethyself.seleniumjavawithcopilot.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static final Properties properties = new Properties();
    private static final String ENV_KEY = "env";

    static {
        String env = System.getProperty(ENV_KEY, "dev");
        String configFile = String.format("config-%s.properties", env);
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream(configFile)) {
            if (input != null) {
                properties.load(input);
            } else {
                // Fallback to default config.properties
                try (InputStream defaultInput = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
                    if (defaultInput != null) {
                        properties.load(defaultInput);
                    } else {
                        throw new RuntimeException("No config file found");
                    }
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config file", e);
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}
