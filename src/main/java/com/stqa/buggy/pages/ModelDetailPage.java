package com.stqa.buggy.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ModelDetailPage extends BasePage {
    private static final By VOTES = By.xpath("//h4[contains(.,'Votes:')]/strong");
    private static final By STATUS = By.cssSelector("div.card-block p.card-text");
    private static final By COMMENTS = By.cssSelector("table.table tbody tr td:nth-child(3)");

    public ModelDetailPage(WebDriver driver) {
        super(driver);
    }

    public int getVotesCount() {
        return Integer.parseInt(text(VOTES));
    }

    public void voteWithComment(String comment) {
        type(By.id("comment"), comment);
        click(By.xpath("//button[normalize-space()='Vote!']"));
        waitVisible(STATUS);
    }

    public String getVoteStatusText() {
        return text(STATUS);
    }

    public boolean hasComments() {
        waitVisible(COMMENTS);
        return !driver.findElements(COMMENTS).isEmpty();
    }
}
