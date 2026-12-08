package com.epam.training.student_arkadii_ilinov.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChromeDriverCreator extends DriverCreator {
    @Override
    protected WebDriver createDriver() {
        return new ChromeDriver();
    }
}
