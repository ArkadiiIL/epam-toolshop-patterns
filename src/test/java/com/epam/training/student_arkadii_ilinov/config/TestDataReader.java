package com.epam.training.student_arkadii_ilinov.config;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.Properties;

public final class TestDataReader {
    private static TestDataReader instance;
    private static final Logger LOGGER = LogManager.getLogger(TestDataReader.class);
    private final String propertiesFile;
    private final Properties properties;

    private TestDataReader() {
        propertiesFile = ConfigReader.getEnvironment() + ".properties";
        properties = loadProperties();
    }

    public static synchronized TestDataReader getInstance() {
        if (instance == null) {
            instance = new TestDataReader();
        }
        return instance;
    }

    public String getBaseUrl() {
        return readProperty("base.url");
    }

    public String readProperty(String key) {
        String property = properties.getProperty(key);
        if (property == null) {
            throw new IllegalStateException(
                    "Property '%s' not found in '%s'".formatted(key, propertiesFile)
            );
        }
        return property;
    }

    private Properties loadProperties() {
        Properties loadedProperties = new Properties();
        try (InputStream fileStream = TestDataReader.class.getClassLoader().getResourceAsStream(propertiesFile)) {
            if (fileStream == null) {
                throw new IllegalStateException(
                        "Properties file '%s' not found in classpath".formatted(propertiesFile)
                );
            }
            loadedProperties.load(fileStream);
            LOGGER.info("Loaded test data from '{}'", propertiesFile);
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to load properties file '%s'".formatted(propertiesFile), e);
        }
        return loadedProperties;
    }
}
