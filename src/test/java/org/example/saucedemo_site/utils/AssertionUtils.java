package org.example.saucedemo_site.utils;

import com.microsoft.playwright.Page;

public class AssertionUtils {

    public static void assertPageTitle(Page page, String expectedTitle){
        assert page.title().equals(expectedTitle) : "Expected title: " + expectedTitle + " but got: " + page.title();
    }

    public static void assertUrlContains(Page page, String expectedUrl){
        assert page.url().contains(expectedUrl) : "Expected URL to contain: " + expectedUrl + " but got: " + page.url();
    }

    public static void assertElementVisible(Page page, String selector){
        assert page.locator(selector).isVisible() : "Element not visible: " + selector;
    }

    public static void assertElementNotVisible(Page page, String selector){
        assert !page.locator(selector).isVisible() : "Element should not be visible: " + selector;
    }

    public static void assertTextContent(Page page, String selector, String expectedText){
        String actualText = page.locator(selector).textContent();
        assert actualText.contains(expectedText) : "Expected text to contain: " + expectedText + " but got: " + actualText;
    }

    public static void assertElementCount(Page page, String selector, int expectedCount){
        int actualCount = page.locator(selector).count();
        assert actualCount == expectedCount : "Expected " + expectedCount + " elements but found: " + actualCount;
    }
}
