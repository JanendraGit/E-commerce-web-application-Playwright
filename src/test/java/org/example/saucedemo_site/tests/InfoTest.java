package org.example.saucedemo_site.tests;

import org.example.saucedemo_site.base.BaseTest;
import org.example.saucedemo_site.page.CartPage;
import org.example.saucedemo_site.page.ConfirmationPage;
import org.example.saucedemo_site.page.InventoryPage;
import org.example.saucedemo_site.page.LoginPage;
import org.example.saucedemo_site.page.OverviewPage;
import org.example.saucedemo_site.page.infoPage;
import org.example.saucedemo_site.utils.TestDataUtils;
import org.junit.jupiter.api.Test;

public class InfoTest extends BaseTest {

    @Test
    public void testCompleteCheckoutFlow(){
        // Login
        LoginPage loginPage = new LoginPage(page);
        loginPage.login(TestDataUtils.VALID_USERNAME, TestDataUtils.VALID_PASSWORD);

        // Add items to cart
        InventoryPage inventoryPage = new InventoryPage(page);
        inventoryPage.addItemToCart();
        inventoryPage.addBikeLightToCart();
        inventoryPage.goToCart();

        // Go to checkout
        CartPage cartPage = new CartPage(page);
        cartPage.goToCheckout();

        // Fill customer information
        infoPage infoPage = new infoPage(page);
        infoPage.info(TestDataUtils.FIRST_NAME, TestDataUtils.LAST_NAME, TestDataUtils.POSTAL_CODE);
        infoPage.clickContinueButton();

        // Review order
        OverviewPage overviewPage = new OverviewPage(page);
        String totalPrice = overviewPage.getTotalPrice();
        System.out.println("Total Price: " + totalPrice);
        overviewPage.clickFinish();

        // Verify order completion
        ConfirmationPage confirmationPage = new ConfirmationPage(page);
        assert confirmationPage.isOrderComplete() : "Order completion page not displayed";
        String confirmationMsg = confirmationPage.getConfirmationMessage();
        System.out.println("Confirmation Message: " + confirmationMsg);
        assert confirmationMsg.contains("Thank you") : "Confirmation message not found";
    }

    @Test
    public void testCustomerInfoEntry(){
        LoginPage loginPage = new LoginPage(page);
        loginPage.login(TestDataUtils.VALID_USERNAME, TestDataUtils.VALID_PASSWORD);

        InventoryPage inventoryPage = new InventoryPage(page);
        inventoryPage.addItemToCart();
        inventoryPage.goToCart();

        CartPage cartPage = new CartPage(page);
        cartPage.goToCheckout();

        infoPage infoPage = new infoPage(page);
        infoPage.info(TestDataUtils.FIRST_NAME, TestDataUtils.LAST_NAME, TestDataUtils.POSTAL_CODE);
        infoPage.clickContinueButton();
    }
}
