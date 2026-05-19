package org.example.saucedemo_site.page;

import com.microsoft.playwright.Page;

public class CheckoutPage {
    private Page page;

    public CheckoutPage(Page page) {
        this.page = page;
    }

    private String checkoutButton = "#checkout";

    public void clickCheckout(){
        page.click(checkoutButton);
    }

    public boolean isCheckoutPageDisplayed(){
        return page.url().contains("checkout");
    }
}
