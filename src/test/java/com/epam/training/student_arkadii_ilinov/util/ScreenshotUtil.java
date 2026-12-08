package com.epam.training.student_arkadii_ilinov.util;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ScreenshotUtil {
    private static final Logger LOGGER = LogManager.getLogger(ScreenshotUtil.class);

    private ScreenshotUtil() {
    }

    public static void saveScreenshot(WebDriver driver, String testName) {
        if (driver == null) {
            LOGGER.warn("Screenshot not taken: no browser for test {}", testName);
            return;
        }
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
        Path path = Path.of("target", "screenshots", "%s_%s.png".formatted(testName, timestamp));
        try {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Files.createDirectories(path.getParent());
            Files.write(path, screenshot);
            LOGGER.info("Screenshot saved: {}", path.toAbsolutePath());
        } catch (IOException | WebDriverException e) {
            LOGGER.error("Failed to save screenshot for test {}", testName, e);
        }
    }
}
