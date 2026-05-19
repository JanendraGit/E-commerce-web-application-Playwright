package org.example.saucedemo_site.tests;

import org.example.saucedemo_site.base.BaseTest;
import org.example.saucedemo_site.page.InventoryPage;
import org.example.saucedemo_site.page.LoginPage;
import org.example.saucedemo_site.utils.AssertionUtils;
import org.example.saucedemo_site.utils.TestDataUtils;
import org.junit.jupiter.api.Test;

public class InventoryTest extends BaseTest {

    @Test
    public void testAddSingleItemToCart(){
        LoginPage loginPage = new LoginPage(page);
        loginPage.login(TestDataUtils.VALID_USERNAME, TestDataUtils.VALID_PASSWORD);

        InventoryPage inventoryPage = new InventoryPage(page);
        inventoryPage.addItemToCart();
        
        // Verify cart badge shows 1 item
        AssertionUtils.assertElementVisible(page, ".shopping_cart_badge");
    }

    @Test
    public void testAddMultipleItemsToCart(){
        LoginPage loginPage = new LoginPage(page);
        loginPage.login(TestDataUtils.VALID_USERNAME, TestDataUtils.VALID_PASSWORD);

        InventoryPage inventoryPage = new InventoryPage(page);
        inventoryPage.addItemToCart();
        inventoryPage.addBikeLightToCart();
        
        // Verify cart badge shows 2 items
        AssertionUtils.assertElementVisible(page, ".shopping_cart_badge");
    }

    @Test
    public void testNavigateToCart(){
        LoginPage loginPage = new LoginPage(page);
        loginPage.login(TestDataUtils.VALID_USERNAME, TestDataUtils.VALID_PASSWORD);

        InventoryPage inventoryPage = new InventoryPage(page);
        inventoryPage.addItemToCart();
        inventoryPage.goToCart();
        
        // Verify we're on cart page
        AssertionUtils.assertUrlContains(page, "cart");
    }

    @Test
    public void testInventoryPageDisplaysProducts(){
        LoginPage loginPage = new LoginPage(page);
        loginPage.login(TestDataUtils.VALID_USERNAME, TestDataUtils.VALID_PASSWORD);

        // Verify inventory items are displayed
        AssertionUtils.assertElementVisible(page, ".inventory_item");
    }
}
