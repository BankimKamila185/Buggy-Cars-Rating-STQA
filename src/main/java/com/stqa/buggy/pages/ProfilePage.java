package com.stqa.buggy.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProfilePage extends BasePage {
    public ProfilePage(WebDriver driver) {
        super(driver);
    }

    public void updateProfile(String firstName, String lastName, String address, String phone, String hobby) {
        type(By.id("firstName"), firstName);
        type(By.id("lastName"), lastName);
        type(By.id("address"), address);
        type(By.id("phone"), phone);
        selectText(By.id("hobby"), hobby);
        click(By.cssSelector("button[type='submit']"));
    }

    public String getSuccessMessage() {
        return text(By.cssSelector("div.result.alert.alert-success"));
    }
}
