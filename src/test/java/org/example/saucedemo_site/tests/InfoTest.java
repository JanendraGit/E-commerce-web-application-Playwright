package org.example.saucedemo_site.tests;

import org.example.saucedemo_site.base.BaseTest;
import org.example.saucedemo_site.page.CartPage;
import org.example.saucedemo_site.page.InventoryPage;
import org.example.saucedemo_site.page.LoginPage;
import org.example.saucedemo_site.page.infoPage;
import org.junit.jupiter.api.Test;

public class InfoTest extends BaseTest{
    
    // @Test
    // public void customerInfo(){

    //     LoginPage loginPage = new LoginPage(page);
    //     loginPage.login("standard_user", "secret_sauce");

    //     InventoryPage inventoryPage = new InventoryPage(page);
    //     inventoryPage.addItemToCart();
    //     inventoryPage.goToCart();

    //     CartPage cartPage = new CartPage(page);
    //     cartPage.continueShopping();
    //     inventoryPage.addBikeLightToCart();
    //     inventoryPage.goToCart();
    //     cartPage.removeCartItem();
    //     cartPage.goToCheckout();

    //     infoPage infoPage = new infoPage(page);
    //     infoPage.info("John", "Doe", "12345");
    //     infoPage.clickContinueButton();


    // }




@Test
public void customerInfo(){

    LoginPage loginPage = new LoginPage(page);
    loginPage.login("standard_user", "secret_sauce");

    InventoryPage inventoryPage = new InventoryPage(page);
    inventoryPage.addItemToCart();
    inventoryPage.goToCart();

    CartPage cartPage = new CartPage(page);
    cartPage.continueShopping();

    InventoryPage inventoryPage2 = new InventoryPage(page);
    inventoryPage2.addBikeLightToCart();
    inventoryPage2.goToCart();

    CartPage cartPage2 = new CartPage(page);
    cartPage2.removeCartItem();
    cartPage2.goToCheckout();


    infoPage infoPage = new infoPage(page);
    infoPage.info("John", "Doe", "12345");
    // infoPage.clickContinueButton();
}
}
