package org.example.saucedemo_site.tests;

import org.example.saucedemo_site.base.BaseTest;
import org.example.saucedemo_site.page.LoginPage;
import org.junit.jupiter.api.Test;

public class LoginTest extends BaseTest {

    @Test
    public void testLogin(){
        LoginPage loginPage = new LoginPage(page);
        loginPage.login("standard_user", "secret_sauce");
    }
}
