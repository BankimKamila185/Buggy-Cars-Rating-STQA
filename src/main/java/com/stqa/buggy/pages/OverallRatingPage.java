package com.stqa.buggy.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OverallRatingPage extends BasePage {
    private static final By ROWS = By.cssSelector("table.cars tbody tr");
    private static final By FIRST_MODEL = By.cssSelector("table.cars tbody tr:first-child td a[href*='/model/']");

    public OverallRatingPage(WebDriver driver) {
        super(driver);
    }

    public int getDisplayedRowCount() {
        waitVisible(ROWS);
        return driver.findElements(ROWS).size();
    }

    public ModelDetailPage openFirstModel() {
        click(FIRST_MODEL);
        return new ModelDetailPage(driver);
    }
}
