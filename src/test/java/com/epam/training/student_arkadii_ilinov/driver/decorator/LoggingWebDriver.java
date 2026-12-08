package com.epam.training.student_arkadii_ilinov.driver.decorator;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class LoggingWebDriver extends WebDriverDecorator {
    private static final Logger LOGGER = LogManager.getLogger(LoggingWebDriver.class);

    public LoggingWebDriver(WebDriver driver) {
        super(driver);
    }

    @Override
    public void get(String url) {
        LOGGER.info("Navigating to {}", url);
        super.get(url);
    }

    @Override
    public WebElement findElement(By by) {
        LOGGER.trace("Finding element {}", by);
        return super.findElement(by);
    }

    @Override
    public List<WebElement> findElements(By by) {
        LOGGER.trace("Finding elements {}", by);
        return super.findElements(by);
    }
}
