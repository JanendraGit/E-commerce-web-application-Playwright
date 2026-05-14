package org.example.saucedemo_site.page;

import com.microsoft.playwright.Page;

public class CartPage {
    private Page page;

    public CartPage(Page page) {
        this.page = page;
    }

    private String continueShoppingButton = "#continue-shopping";
    private String cartItemRemoveButton = "#remove-sauce-labs-backpack";
    private String checkoutButton = "#checkout";


    public void continueShopping(){
        page.click(continueShoppingButton);
    }

    public void removeCartItem(){
        page.click(cartItemRemoveButton);
    }
    
    public void goToCheckout(){
        page.click(checkoutButton);
    }
}
