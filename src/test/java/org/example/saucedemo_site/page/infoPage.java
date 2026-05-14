package org.example.saucedemo_site.page;

import com.microsoft.playwright.Page;

public class infoPage {

    private Page page;

    public infoPage(Page page) {
        this.page = page;
    }

    // private String continueButton = "#continue";

    public void info(String firstName, String lastName, String postalCode){
        page.fill("#first-name", firstName);
        page.fill("#last-name", lastName);
        page.fill("#postal-code", postalCode);
    }

    // public void clickContinueButton(){
    //     page.locator(continueButton).click(new com.microsoft.playwright.options.ClickOptions().setTimeout(60000));
    // }
}
