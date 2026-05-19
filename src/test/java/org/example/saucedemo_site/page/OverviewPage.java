package org.example.saucedemo_site.page;

import com.microsoft.playwright.Page;

public class OverviewPage {
    private Page page;

    public OverviewPage(Page page) {
        this.page = page;
    }

    private String finishButton = "#finish";
    private String cancelButton = "#cancel";

    public void clickFinish(){
        page.click(finishButton);
    }

    public void clickCancel(){
        page.click(cancelButton);
    }

    public String getTotalPrice(){
        return page.locator(".summary_total_label").textContent();
    }
}
