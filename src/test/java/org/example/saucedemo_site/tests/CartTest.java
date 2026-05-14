package org.example.saucedemo_site.tests;

import org.example.saucedemo_site.base.BaseTest;
import org.example.saucedemo_site.page.CartPage;
import org.example.saucedemo_site.page.InventoryPage;
import org.example.saucedemo_site.page.LoginPage;
import org.junit.jupiter.api.Test;


public class CartTest extends BaseTest{

    @Test
    public void testCart(){

        LoginPage loginPage = new LoginPage(page);
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(page);
        inventoryPage.addItemToCart();
        inventoryPage.goToCart();

        CartPage cartPage = new CartPage(page);
        cartPage.continueShopping();
        inventoryPage.addBikeLightToCart();
        inventoryPage.goToCart();
        cartPage.removeCartItem();
        cartPage.goToCheckout();

        

    }
}
