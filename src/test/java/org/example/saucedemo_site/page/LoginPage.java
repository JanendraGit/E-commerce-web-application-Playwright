package org.example.saucedemo_site.page;

import com.microsoft.playwright.Page;

public class LoginPage {

    private Page page;

    private String username = "#user-name";
    private String password = "#password";
    private String loginButton = "#login-button";

    public LoginPage(Page page) {
        this.page = page;
    }

    public void login(String user, String pass){
        page.fill(username, user);
        page.fill(password, pass);
        page.click(loginButton);
    }
}
