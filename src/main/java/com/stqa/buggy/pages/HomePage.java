package com.stqa.buggy.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private static final By LOGIN_INPUT = By.cssSelector("input[name='login']");
    private static final By PASSWORD_INPUT = By.cssSelector("input[name='password']");
    private static final By LOGIN_BTN = By.cssSelector("form button[type='submit']");
    private static final By REGISTER_LINK = By.cssSelector("a[href='/register']");
    private static final By INVALID_MSG = By.cssSelector("span.label.label-warning");
    private static final By GREETING = By.xpath("//span[contains(@class,'nav-link') and contains(.,'Hi,')]");
    private static final By PROFILE_LINK = By.cssSelector("a[href='/profile']");
    private static final By LOGOUT_LINK = By.xpath("//a[normalize-space()='Logout']");
    private static final By OVERALL_LINK = By.cssSelector("a[href='/overall']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open(String url) {
        driver.get(url);
        try {
            waitVisible(OVERALL_LINK);
        } catch (TimeoutException e) {
            driver.navigate().refresh();
            waitVisible(OVERALL_LINK);
        }
        return this;
    }

    public boolean areDashboardCardsVisible() {
        return visible(By.xpath("//h2[normalize-space()='Popular Make']"))
                && visible(By.xpath("//h2[normalize-space()='Popular Model']"))
                && visible(By.xpath("//h2[normalize-space()='Overall Rating']"));
    }

    public RegisterPage clickRegister() {
        click(REGISTER_LINK);
        return new RegisterPage(driver);
    }

    public HomePage login(String user, String pass) {
        type(LOGIN_INPUT, user);
        type(PASSWORD_INPUT, pass);
        click(LOGIN_BTN);
        return this;
    }

    public String getInvalidLoginMessage() { return text(INVALID_MSG); }
    public boolean isUserLoggedIn() { return visible(GREETING) && visible(LOGOUT_LINK); }
    public String getGreetingText() { return text(GREETING); }
    public boolean isLoginFormVisible() { return visible(LOGIN_INPUT) && visible(LOGIN_BTN); }

    public HomePage logout() {
        click(LOGOUT_LINK);
        waitVisible(LOGIN_INPUT);
        return this;
    }

    public OverallRatingPage goToOverallRating() {
        click(OVERALL_LINK);
        return new OverallRatingPage(driver);
    }

    public ProfilePage goToProfile() {
        click(PROFILE_LINK);
        return new ProfilePage(driver);
    }
}
