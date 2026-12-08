package com.epam.training.student_arkadii_ilinov.driver.creator;

import com.epam.training.student_arkadii_ilinov.driver.decorator.LoggingWebDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;

public abstract class DriverCreator {
    private static final int DEFAULT_WIDTH = 1920;
    private static final int DEFAULT_HEIGHT = 1080;

    protected abstract WebDriver createDriver();

    public final WebDriver create() {
        WebDriver driver = createDriver();
        driver.manage().window().setSize(new Dimension(DEFAULT_WIDTH, DEFAULT_HEIGHT));
        return new LoggingWebDriver(driver);
    }
}
