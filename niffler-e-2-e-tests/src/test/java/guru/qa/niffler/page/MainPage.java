package guru.qa.niffler.page;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import guru.qa.niffler.page.components.HeaderComponent;
import guru.qa.niffler.page.components.UserProfileMenuComponent;
import lombok.Getter;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class MainPage {

  @Getter
  private final HeaderComponent headerComponent = new HeaderComponent();

  @Getter
  private final UserProfileMenuComponent userProfileMenuComponent = new UserProfileMenuComponent();

  private final ElementsCollection tableRows = $("#spendings tbody").$$("tr");
  private final SelenideElement statistic = $("#stat"),
          spending = $("#spendings");

  public EditSpendingPage editSpending(String spendingDescription) {
    tableRows.find(text(spendingDescription)).$$("td").get(5).click();
    return new EditSpendingPage();
  }

  public void checkThatTableContainsSpending(String spendingDescription) {
    tableRows.find(text(spendingDescription)).should(visible);
  }

  public void checkSuccessLogin() {
    statistic.shouldBe(visible);
    spending.shouldBe(visible);
  }
}
