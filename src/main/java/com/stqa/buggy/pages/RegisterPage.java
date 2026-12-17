package com.stqa.buggy.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {
    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void registerUser(String username, String firstName, String lastName, String password) {
        type(By.id("username"), username);
        type(By.id("firstName"), firstName);
        type(By.id("lastName"), lastName);
        type(By.id("password"), password);
        type(By.id("confirmPassword"), password);
        click(By.cssSelector("div.my-form button[type='submit']"));
    }

    public String getSuccessMessage() {
        return text(By.cssSelector("div.result.alert.alert-success"));
    }
}
