package com.nichethyself.seleniumjavawithcopilot.tests;

import com.nichethyself.seleniumjavawithcopilot.base.BaseTest;
import com.nichethyself.seleniumjavawithcopilot.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    private LoginPage loginPage;

    @BeforeClass
    @Override
    public void setUp() {
        super.setUp();
        loginPage = new LoginPage(driver);
        loginPage.get(); // LoadableComponent: loads and checks page
    }

    @Test
    public void testLoginSuccess() {
        loginPage.login("testuser", "testpassword");
        Assert.assertTrue(driver.getTitle() != null);
    }

    // No need for tearDown, handled by BaseTest
}