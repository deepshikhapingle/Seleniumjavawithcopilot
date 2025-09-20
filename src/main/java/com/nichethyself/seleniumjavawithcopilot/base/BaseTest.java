package com.nichethyself.seleniumjavawithcopilot.base;

import com.nichethyself.seleniumjavawithcopilot.utils.ConfigReader;
import com.nichethyself.seleniumjavawithcopilot.utils.WebDriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public abstract class BaseTest {
    protected WebDriver driver;

    @BeforeClass
    public void setUp() {
        driver = WebDriverFactory.createDriver();
        String baseUrl = ConfigReader.getProperty("baseUrl");
        driver.get(baseUrl);
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

// If you still see TestNG errors, try a full clean and rebuild in your IDE. The code below is correct for TestNG and Selenium 4.x.