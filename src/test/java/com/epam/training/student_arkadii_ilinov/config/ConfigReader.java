package com.epam.training.student_arkadii_ilinov.config;

public final class ConfigReader {
    private ConfigReader() {
    }

    public static String getBrowser() {
        return System.getProperty("browser", "chrome");
    }

    public static String getEnvironment() {
        return System.getProperty("environment", "dev");
    }
}
