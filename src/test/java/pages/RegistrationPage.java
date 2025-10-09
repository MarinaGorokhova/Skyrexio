package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class RegistrationPage {
    private final SelenideElement titleRegistrationPage = $x("//h1[text()='Начнём']");

    @Step("Проверка загрузки заголовка страницы регистрации")
    public void registrationPageLoaded() {
        titleRegistrationPage.shouldBe(visible);
    }
}
