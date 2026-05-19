package org.example.saucedemo_site.tests;

import org.example.saucedemo_site.base.BaseTest;
import org.example.saucedemo_site.page.CartPage;
import org.example.saucedemo_site.page.InventoryPage;
import org.example.saucedemo_site.page.LoginPage;
import org.example.saucedemo_site.utils.AssertionUtils;
import org.example.saucedemo_site.utils.TestDataUtils;
import org.junit.jupiter.api.Test;


public class CartTest extends BaseTest{

    @Test
    public void testCartWorkflow(){
        LoginPage loginPage = new LoginPage(page);
        loginPage.login(TestDataUtils.VALID_USERNAME, TestDataUtils.VALID_PASSWORD);

        InventoryPage inventoryPage = new InventoryPage(page);
        inventoryPage.addItemToCart();
        inventoryPage.goToCart();

        CartPage cartPage = new CartPage(page);
        AssertionUtils.assertUrlContains(page, "cart");
        
        cartPage.continueShopping();
        AssertionUtils.assertUrlContains(page, "inventory");
        
        inventoryPage.addBikeLightToCart();
        inventoryPage.goToCart();
        
        cartPage.removeCartItem();
        AssertionUtils.assertElementNotVisible(page, "#remove-sauce-labs-backpack");
        
        cartPage.goToCheckout();
        AssertionUtils.assertUrlContains(page, "checkout");
    }

    @Test
    public void testContinueShoppingButton(){
        LoginPage loginPage = new LoginPage(page);
        loginPage.login(TestDataUtils.VALID_USERNAME, TestDataUtils.VALID_PASSWORD);

        InventoryPage inventoryPage = new InventoryPage(page);
        inventoryPage.addItemToCart();
        inventoryPage.goToCart();

        CartPage cartPage = new CartPage(page);
        cartPage.continueShopping();
        
        AssertionUtils.assertUrlContains(page, "inventory");
    }

    @Test
    public void testRemoveItemFromCart(){
        LoginPage loginPage = new LoginPage(page);
        loginPage.login(TestDataUtils.VALID_USERNAME, TestDataUtils.VALID_PASSWORD);

        InventoryPage inventoryPage = new InventoryPage(page);
        inventoryPage.addItemToCart();
        inventoryPage.goToCart();

        CartPage cartPage = new CartPage(page);
        cartPage.removeCartItem();
        
        // Verify item is removed
        AssertionUtils.assertElementNotVisible(page, "#remove-sauce-labs-backpack");
    }

    @Test
    public void testCheckoutFromCart(){
        LoginPage loginPage = new LoginPage(page);
        loginPage.login(TestDataUtils.VALID_USERNAME, TestDataUtils.VALID_PASSWORD);

        InventoryPage inventoryPage = new InventoryPage(page);
        inventoryPage.addItemToCart();
        inventoryPage.goToCart();

        CartPage cartPage = new CartPage(page);
        cartPage.goToCheckout();
        
        AssertionUtils.assertUrlContains(page, "checkout-step-one");
    }
}
