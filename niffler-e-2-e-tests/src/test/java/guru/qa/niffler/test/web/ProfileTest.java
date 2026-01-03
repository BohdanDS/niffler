package guru.qa.niffler.test.web;

import com.codeborne.selenide.Selenide;
import guru.qa.niffler.jupiter.annotation.Category;
import guru.qa.niffler.jupiter.annotation.meta.User;
import guru.qa.niffler.model.CategoryJson;
import guru.qa.niffler.page.LoginPage;
import guru.qa.niffler.page.ProfilePage;
import org.junit.jupiter.api.Test;

public class ProfileTest {

    ProfilePage profilePage = new ProfilePage();

    //    @Category(
//            username = "Bohdanqq",
//            archived = true
//    )
    @User(
            username = "Bohdan",
            categories = @Category(
                    archived = true
            )
    )
    @Test
    void archivedCategoryShouldBePresentInList(CategoryJson category) {
        Selenide.open("http://127.0.0.1:9000/", LoginPage.class)
                .login(category.username(), "123")
                .checkSuccessLogin();
//        profilePage.clickArchivedCheckbox().checkCategoryInCategoryList(category.name());
    }

    @Test
    void activeCategoryShouldBePresentInList() {

    }
}
