package pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class BotsPage {
    private final SelenideElement TITLE = $x("//h2[text()='Результаты ботов']");
    private final SelenideElement BOTS_TAB = $x("//button[contains(@class,'tw-group') and contains(.,'Боты')]");
    private final SelenideElement MY_BOTS = $x("//a[@href='/trading-bots/my-bots']");

    @Step("Наведение на пункт меню Боты")
    public BotsPage botsHover() {
        BOTS_TAB.hover();
        return this;
    }

    @Step("Клик по пункту меню Мои боты")
    public BotsPage myBotsLoaded() {
        MY_BOTS.should(Condition.exist).shouldBe(visible).click();
        return this;
    }

    @Step("Проверка загрузки заголовка страницы Мои боты")
    public BotsPage botsPageLoaded() {
        TITLE.should(Condition.exist).shouldBe(visible);
        return this;
    }
}
