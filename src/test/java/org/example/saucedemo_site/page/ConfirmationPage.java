package org.example.saucedemo_site.page;

import com.microsoft.playwright.Page;

public class ConfirmationPage {
    private Page page;

    public ConfirmationPage(Page page) {
        this.page = page;
    }

    private String backToProductsButton = "#back-to-products";
    private String confirmationMessage = ".complete-header";

    public void clickBackToProducts(){
        page.click(backToProductsButton);
    }

    public String getConfirmationMessage(){
        return page.locator(confirmationMessage).textContent();
    }

    public boolean isOrderComplete(){
        return page.locator(confirmationMessage).isVisible();
    }
}
