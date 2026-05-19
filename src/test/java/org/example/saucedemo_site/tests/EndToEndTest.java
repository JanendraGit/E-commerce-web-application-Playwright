package org.example.saucedemo_site.tests;

import org.example.saucedemo_site.base.BaseTest;
import org.example.saucedemo_site.page.CartPage;
import org.example.saucedemo_site.page.ConfirmationPage;
import org.example.saucedemo_site.page.InventoryPage;
import org.example.saucedemo_site.page.LoginPage;
import org.example.saucedemo_site.page.OverviewPage;
import org.example.saucedemo_site.page.infoPage;
import org.example.saucedemo_site.utils.AssertionUtils;
import org.example.saucedemo_site.utils.TestDataUtils;
import org.junit.jupiter.api.Test;

public class EndToEndTest extends BaseTest {

    @Test
    public void testCompleteE2EPurchaseFlow(){
        // Step 1: Login
        LoginPage loginPage = new LoginPage(page);
        loginPage.login(TestDataUtils.VALID_USERNAME, TestDataUtils.VALID_PASSWORD);
        AssertionUtils.assertUrlContains(page, "inventory");

        // Step 2: Add items to cart
        InventoryPage inventoryPage = new InventoryPage(page);
        inventoryPage.addItemToCart();
        inventoryPage.addBikeLightToCart();

        // Step 3: Navigate to cart
        inventoryPage.goToCart();
        AssertionUtils.assertUrlContains(page, "cart");

        // Step 4: Proceed to checkout
        CartPage cartPage = new CartPage(page);
        cartPage.goToCheckout();
        AssertionUtils.assertUrlContains(page, "checkout-step-one");

        // Step 5: Fill customer information
        infoPage infoPageObj = new infoPage(page);
        infoPageObj.info(TestDataUtils.FIRST_NAME, TestDataUtils.LAST_NAME, TestDataUtils.POSTAL_CODE);
        infoPageObj.clickContinueButton();
        AssertionUtils.assertUrlContains(page, "checkout-step-two");

        // Step 6: Review order summary
        OverviewPage overviewPage = new OverviewPage(page);
        String totalPrice = overviewPage.getTotalPrice();
        System.out.println("Order Total: " + totalPrice);
        assert totalPrice != null && !totalPrice.isEmpty() : "Total price not displayed";

        // Step 7: Complete purchase
        overviewPage.clickFinish();
        AssertionUtils.assertUrlContains(page, "checkout-complete");

        // Step 8: Verify order completion
        ConfirmationPage confirmationPage = new ConfirmationPage(page);
        assert confirmationPage.isOrderComplete() : "Order completion not verified";
        System.out.println("Order completed successfully!");
    }

    @Test
    public void testPurchaseMultipleItems(){
        LoginPage loginPage = new LoginPage(page);
        loginPage.login(TestDataUtils.VALID_USERNAME, TestDataUtils.VALID_PASSWORD);

        InventoryPage inventoryPage = new InventoryPage(page);
        inventoryPage.addItemToCart();
        inventoryPage.addBikeLightToCart();

        inventoryPage.goToCart();

        CartPage cartPage = new CartPage(page);
        cartPage.goToCheckout();

        infoPage infoPageObj = new infoPage(page);
        infoPageObj.info(TestDataUtils.FIRST_NAME, TestDataUtils.LAST_NAME, TestDataUtils.POSTAL_CODE);
        infoPageObj.clickContinueButton();

        OverviewPage overviewPage = new OverviewPage(page);
        overviewPage.clickFinish();

        ConfirmationPage confirmationPage = new ConfirmationPage(page);
        assert confirmationPage.isOrderComplete() : "Multiple items purchase failed";
    }

    @Test
    public void testCartOperationsBeforeCheckout(){
        LoginPage loginPage = new LoginPage(page);
        loginPage.login(TestDataUtils.VALID_USERNAME, TestDataUtils.VALID_PASSWORD);

        InventoryPage inventoryPage = new InventoryPage(page);
        inventoryPage.addItemToCart();
        inventoryPage.goToCart();

        CartPage cartPage = new CartPage(page);
        
        // Continue shopping and add more items
        cartPage.continueShopping();
        inventoryPage.addBikeLightToCart();
        inventoryPage.goToCart();

        // Remove an item
        cartPage.removeCartItem();

        // Proceed to checkout
        cartPage.goToCheckout();
        AssertionUtils.assertUrlContains(page, "checkout-step-one");
    }
}
