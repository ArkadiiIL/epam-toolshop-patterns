package com.epam.training.student_arkadii_ilinov.driver.creator;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class EdgeDriverCreator extends DriverCreator {
    @Override
    protected WebDriver createDriver() {
        return new EdgeDriver();
    }
}
