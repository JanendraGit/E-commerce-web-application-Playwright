package org.example.saucedemo_site.tests;

import org.example.saucedemo_site.base.BaseTest;
import org.example.saucedemo_site.page.LoginPage;
import org.example.saucedemo_site.utils.TestDataUtils;
import org.junit.jupiter.api.Test;

public class NegativeLoginTest extends BaseTest {

    @Test
    public void testLoginWithInvalidCredentials(){
        LoginPage loginPage = new LoginPage(page);
        loginPage.login("invalid_user", "invalid_password");
        
        // Verify error message is displayed
        assert page.locator("[data-test='error']").isVisible() || 
               page.locator(".error-message-container").isVisible() : "Error message not displayed for invalid credentials";
    }

    @Test
    public void testLoginWithEmptyUsername(){
        LoginPage loginPage = new LoginPage(page);
        loginPage.login("", "secret_sauce");
        
        // Verify error message is displayed
        assert page.locator("[data-test='error']").isVisible() || 
               page.locator(".error-message-container").isVisible() : "Error message not displayed for empty username";
    }

    @Test
    public void testLoginWithEmptyPassword(){
        LoginPage loginPage = new LoginPage(page);
        loginPage.login("standard_user", "");
        
        // Verify error message is displayed
        assert page.locator("[data-test='error']").isVisible() || 
               page.locator(".error-message-container").isVisible() : "Error message not displayed for empty password";
    }

    @Test
    public void testLoginWithLockedOutUser(){
        LoginPage loginPage = new LoginPage(page);
        loginPage.login(TestDataUtils.LOCKED_OUT_USER, TestDataUtils.VALID_PASSWORD);
        
        // Verify error message is displayed
        assert page.locator("[data-test='error']").isVisible() || 
               page.locator(".error-message-container").isVisible() : "Error message not displayed for locked out user";
    }
}
