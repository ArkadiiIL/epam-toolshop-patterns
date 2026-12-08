package com.epam.training.student_arkadii_ilinov.driver;

import com.epam.training.student_arkadii_ilinov.driver.creator.ChromeDriverCreator;
import com.epam.training.student_arkadii_ilinov.driver.creator.DriverCreator;
import com.epam.training.student_arkadii_ilinov.driver.creator.EdgeDriverCreator;
import com.epam.training.student_arkadii_ilinov.driver.creator.FirefoxDriverCreator;

import java.util.Arrays;
import java.util.Locale;

public enum BrowserType {
    CHROME(new ChromeDriverCreator()),
    FIREFOX(new FirefoxDriverCreator()),
    EDGE(new EdgeDriverCreator());

    private final DriverCreator creator;

    BrowserType(DriverCreator creator) {
        this.creator = creator;
    }

    public DriverCreator getCreator() {
        return creator;
    }

    public static BrowserType fromString(String browser) {
        if (browser == null || browser.isBlank()) {
            throw new IllegalArgumentException(
                    "Browser is not set. Supported: %s".formatted(supportedBrowsers())
            );
        }
        try {
            return valueOf(browser.strip().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            String message = "Unknown browser '%s'. Supported: %s".formatted(browser, supportedBrowsers());
            throw new IllegalArgumentException(message, e);
        }
    }

    private static String supportedBrowsers() {
        return Arrays.toString(values());
    }
}
