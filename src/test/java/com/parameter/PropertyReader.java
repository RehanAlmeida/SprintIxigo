package com.parameter;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * PropertyReader - Utility class for reading properties files
 * Supports reading configuration from .properties files
 */
public class PropertyReader {
    
    private static Properties properties;
    
    /**
     * Load properties file
     */
    public static void loadProperties(String filePath) {
        properties = new Properties();
        try {
            FileInputStream fis = new FileInputStream(filePath);
            properties.load(fis);
            fis.close();
            System.out.println("✓ Properties file loaded: " + filePath);
        } catch (IOException e) {
            System.err.println("✗ Failed to load properties file: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Get property value by key
     */
    public static String getProperty(String key) {
        if (properties == null) {
            throw new IllegalStateException("Properties file not loaded");
        }
        
        String value = properties.getProperty(key);
        if (value == null) {
            System.err.println("⚠ Property key '" + key + "' not found");
        }
        return value;
    }
    
    /**
     * Get property value with default
     */
    public static String getProperty(String key, String defaultValue) {
        if (properties == null) {
            return defaultValue;
        }
        return properties.getProperty(key, defaultValue);
    }
    
    /**
     * Get all properties
     */
    public static Properties getAllProperties() {
        return properties;
    }
    
    /**
     * Check if property exists
     */
    public static boolean hasProperty(String key) {
        return properties != null && properties.containsKey(key);
    }
}