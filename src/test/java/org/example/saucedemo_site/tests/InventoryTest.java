package org.example.saucedemo_site.tests;

import org.example.saucedemo_site.base.BaseTest;
import org.example.saucedemo_site.page.InventoryPage;
import org.example.saucedemo_site.page.LoginPage;
import org.junit.jupiter.api.Test;

public class InventoryTest extends BaseTest {

    @Test
    public void testInventry(){

        LoginPage loginPage = new LoginPage(page);
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(page);
        inventoryPage.addItemToCart();
        inventoryPage.goToCart();

    }

}
