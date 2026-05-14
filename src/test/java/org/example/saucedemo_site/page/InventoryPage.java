package org.example.saucedemo_site.page;

import com.microsoft.playwright.Page;

public class InventoryPage {
    private Page page;

    public InventoryPage(Page page) {
        this.page = page;
    }

    private String addToCartButton = "#add-to-cart-sauce-labs-backpack";
    private String bikeLight = "#add-to-cart-sauce-labs-bike-light";
    private String cartIcon = ".shopping_cart_link";
    
    public void addItemToCart(){
        page.click(addToCartButton);
    }

    public void addBikeLightToCart(){
        page.click(bikeLight);
    }
    
    public void goToCart(){
        page.click(cartIcon);
    }
}
