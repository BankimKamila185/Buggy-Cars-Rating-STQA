package com.stqa.buggy.tests;

import com.stqa.buggy.base.BaseTest;
import com.stqa.buggy.pages.ModelDetailPage;
import com.stqa.buggy.pages.OverallRatingPage;
import com.stqa.buggy.pages.ProfilePage;
import com.stqa.buggy.pages.RegisterPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BuggyCarsTest extends BaseTest {

    private String registerAndLogin(String prefix) {
        String user = prefix + "_" + System.currentTimeMillis();
        String pass = cfg("default.password");
        RegisterPage reg = homePage.clickRegister();
        reg.registerUser(user, "Test", "Student", pass);
        Assert.assertEquals(reg.getSuccessMessage(), "Registration is successful");

        homePage.open(cfg("base.url")).login(user, pass);
        Assert.assertTrue(homePage.isUserLoggedIn(), "User should be logged in");
        return user;
    }

    @Test(priority = 1, description = "TC01: Verify home page and dashboard cards")
    public void tc01_verifyHomePageAndCards() {
        Assert.assertEquals(driver.getTitle(), "Buggy Cars Rating");
        Assert.assertTrue(homePage.areDashboardCardsVisible());
    }

    @Test(priority = 2, description = "TC02: Verify new user registration")
    public void tc02_userRegistrationSuccess() {
        RegisterPage reg = homePage.clickRegister();
        reg.registerUser("stqa_reg_" + System.currentTimeMillis(), "Alice", "Tester", cfg("default.password"));
        Assert.assertEquals(reg.getSuccessMessage(), "Registration is successful");
    }

    @Test(priority = 3, description = "TC03: Verify invalid login error message")
    public void tc03_invalidLoginValidation() {
        homePage.login("nonexistent_stqa_user", "WrongPass123!");
        Assert.assertEquals(homePage.getInvalidLoginMessage(), "Invalid username/password");
    }

    @Test(priority = 4, description = "TC04: Verify valid login and logout")
    public void tc04_validLoginAndLogout() {
        registerAndLogin("stqa_auth");
        Assert.assertTrue(homePage.getGreetingText().contains("Hi, Test"));
        homePage.logout();
        Assert.assertTrue(homePage.isLoginFormVisible());
    }

    @Test(priority = 5, description = "TC05: Verify Overall Rating navigation and voting")
    public void tc05_navigateOverallRatingAndVote() {
        registerAndLogin("stqa_vote");
        OverallRatingPage overall = homePage.goToOverallRating();
        Assert.assertTrue(overall.getDisplayedRowCount() > 0);

        ModelDetailPage model = overall.openFirstModel();
        int votesBefore = model.getVotesCount();
        model.voteWithComment("STQA vote " + System.currentTimeMillis());

        Assert.assertEquals(model.getVoteStatusText(), "Thank you for your vote!");
        Assert.assertEquals(model.getVotesCount(), votesBefore + 1);
        Assert.assertTrue(model.hasComments());
    }

    @Test(priority = 6, description = "TC06: Verify updating user profile")
    public void tc06_updateUserProfile() {
        registerAndLogin("stqa_prof");
        ProfilePage profile = homePage.goToProfile();
        profile.updateProfile("Updated", "User", "123 QA Street", "9876543210", "Reading");
        Assert.assertEquals(profile.getSuccessMessage(), "The profile has been saved successful");
    }
}
