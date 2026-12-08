package com.epam.training.student_arkadii_ilinov.pages;

import com.epam.training.student_arkadii_ilinov.pages.component.Header;
import org.openqa.selenium.WebDriver;

import static org.openqa.selenium.support.ui.ExpectedConditions.urlContains;

public abstract class BasePage extends BaseComponent {
    protected BasePage(WebDriver driver) {
        super(driver);
    }

    public Header header() {
        return new Header(driver);
    }

    protected void waitForUrl(String urlPart) {
        logger.debug("Waiting for URL containing '{}'", urlPart);
        wait.until(urlContains(urlPart));
    }
}
