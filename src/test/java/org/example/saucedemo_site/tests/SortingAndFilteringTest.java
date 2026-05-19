package org.example.saucedemo_site.tests;

import org.example.saucedemo_site.base.BaseTest;
import org.example.saucedemo_site.page.LoginPage;
import org.example.saucedemo_site.utils.TestDataUtils;
import org.junit.jupiter.api.Test;

public class SortingAndFilteringTest extends BaseTest {

    @Test
    public void testDefaultSortingAtoZ(){
        LoginPage loginPage = new LoginPage(page);
        loginPage.login(TestDataUtils.VALID_USERNAME, TestDataUtils.VALID_PASSWORD);

        // Verify default sorting is Name (A to Z)
        assert page.locator("select.product_sort_container").locator("option[selected]").textContent().contains("Name (A to Z)") : 
               "Default sorting is not A to Z";
    }

    @Test
    public void testSortByPriceHighToLow(){
        LoginPage loginPage = new LoginPage(page);
        loginPage.login(TestDataUtils.VALID_USERNAME, TestDataUtils.VALID_PASSWORD);

        // Change sorting to Price (high to low)
        page.selectOption(".product_sort_container", "hilo");
        page.waitForLoadState();

        // Verify sorting has changed
        assert page.locator("select.product_sort_container").locator("option[selected]").textContent().contains("Price (high to low)") : 
               "Sorting not changed to high to low";
    }

    @Test
    public void testProductDisplayCount(){
        LoginPage loginPage = new LoginPage(page);
        loginPage.login(TestDataUtils.VALID_USERNAME, TestDataUtils.VALID_PASSWORD);

        // Verify products are displayed
        int productCount = page.locator(".inventory_item").count();
        assert productCount > 0 : "No products displayed";
        System.out.println("Total products displayed: " + productCount);
    }

    @Test
    public void testProductPriceDisplay(){
        LoginPage loginPage = new LoginPage(page);
        loginPage.login(TestDataUtils.VALID_USERNAME, TestDataUtils.VALID_PASSWORD);

        // Verify each product has a price
        int productCount = page.locator(".inventory_item").count();
        assert productCount > 0 : "No products displayed";
        
        // Check first product has price
        String firstProductPrice = page.locator(".inventory_item").first().locator(".inventory_item_price").textContent();
        assert firstProductPrice != null && !firstProductPrice.isEmpty() && firstProductPrice.contains("$") : 
               "First product does not have a valid price";
    }
}
