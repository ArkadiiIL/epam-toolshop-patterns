package com.epam.training.student_arkadii_ilinov.driver.creator;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class FirefoxDriverCreator extends DriverCreator {
    @Override
    protected WebDriver createDriver() {
        return new FirefoxDriver();
    }
}
