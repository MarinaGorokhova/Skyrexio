package pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class HomePage {
    private final SelenideElement TITLE = $x("//*[text()='Статистика']");

    @Step("Проверка загрузки заголовка главной страницы")
    public void homePageLoaded() {
        TITLE.should(Condition.exist).shouldBe(visible);
    }
}
