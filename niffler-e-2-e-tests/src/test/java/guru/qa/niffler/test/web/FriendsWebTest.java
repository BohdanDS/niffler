package guru.qa.niffler.test.web;

import guru.qa.niffler.jupiter.extension.BrowserExtension;
import guru.qa.niffler.jupiter.extension.UsersQueueExtension;
import guru.qa.niffler.page.FriendsPage;
import guru.qa.niffler.page.LoginPage;
import guru.qa.niffler.page.MainPage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static guru.qa.niffler.jupiter.extension.UsersQueueExtension.UserType.Type.*;
import static guru.qa.niffler.jupiter.extension.UsersQueueExtension.*;

@ExtendWith(BrowserExtension.class)
public class FriendsWebTest {
    MainPage mainPage = new MainPage();
    LoginPage loginPage = new LoginPage();
    FriendsPage friendsPage = new FriendsPage();

    @Test
    @ExtendWith(UsersQueueExtension.class)
    void verifyEmptyFriendTableForNewUser(@UserType(EMPTY) StaticUser user) {
        loginPage.login(user.username(), user.password());
        mainPage.getHeaderComponent().clickOnProfileIcon();
        mainPage.getUserProfileMenuComponent().clickFriendsLink();
        friendsPage.verifyEmptyFriendsTable();
    }

    @Test
    @ExtendWith(UsersQueueExtension.class)
    void verifyUserWithIncomeRequest(@UserType(WITH_INCOME_REQUEST) StaticUser user) {
        loginPage.login(user.username(), user.password());
        mainPage.getHeaderComponent().clickOnProfileIcon();
        mainPage.getUserProfileMenuComponent().clickFriendsLink();
        friendsPage.verifyIncomeInvitation(user.income_requests());
    }

    @Test
    @ExtendWith(UsersQueueExtension.class)
    void verifyUserWithOutcomeRequest(@UserType(WITH_OUTCOME_REQUEST) StaticUser user) {
        loginPage.login(user.username(), user.password());
        mainPage.getHeaderComponent().clickOnProfileIcon();
        mainPage.getUserProfileMenuComponent().clickFriendsLink();
        friendsPage.switchTab().setValueIntoSearch(user.outcome_requests());
        friendsPage.verifyOutcomeRequest(user.outcome_requests());
    }

    @Test
    @ExtendWith(UsersQueueExtension.class)
    void verifyUserWithFriend(@UserType(WITH_FRIEND) StaticUser user) {
        loginPage.login(user.username(), user.password());
        mainPage.getHeaderComponent().clickOnProfileIcon();
        mainPage.getUserProfileMenuComponent().clickFriendsLink();
        friendsPage.verifyFriendsList(user.friend());
    }
}
