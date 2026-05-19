package org.example.saucedemo_site.tests;

import org.example.saucedemo_site.base.BaseTest;
import org.example.saucedemo_site.page.LoginPage;
import org.example.saucedemo_site.utils.AssertionUtils;
import org.example.saucedemo_site.utils.TestDataUtils;
import org.junit.jupiter.api.Test;

public class LoginTest extends BaseTest {

    @Test
    public void testValidLogin(){
        LoginPage loginPage = new LoginPage(page);
        loginPage.login(TestDataUtils.VALID_USERNAME, TestDataUtils.VALID_PASSWORD);
        
        // Wait for navigation and verify
        page.waitForLoadState();
        AssertionUtils.assertUrlContains(page, "inventory");
    }

    @Test
    public void testLoginWithStandardUser(){
        LoginPage loginPage = new LoginPage(page);
        loginPage.login("standard_user", "secret_sauce");
        
        // Verify that we're logged in by checking if products are displayed
        AssertionUtils.assertElementVisible(page, ".inventory_item");
    }

    @Test
    public void testLoginPageDisplayed(){
        // Verify login page is displayed at the start
        AssertionUtils.assertElementVisible(page, "#user-name");
        AssertionUtils.assertElementVisible(page, "#password");
        AssertionUtils.assertElementVisible(page, "#login-button");
    }
}
