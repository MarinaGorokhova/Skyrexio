package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class LoginPage {
    private final SelenideElement emailInput = $x("//*[@placeholder='Email']");
    private final SelenideElement passwordInput = $x("//*[@placeholder='Пароль']");
    private final SelenideElement submit = $x("//*[@type='submit']");
    private final SelenideElement registration = $x("//*[text()='Регистрация']");
    private String user;
    private String password;

    public LoginPage(String user, String password) {
        this.user = user;
        this.password = password;
    }

    @Step("Открытие браузера")
    public LoginPage openPage() {
        open("/login");
        return this;
    }

    @Step("Логинимся под кредами пользователя:логин= {user.email}, пароль= ******")
    public LoginPage login() {
        emailInput.setValue(user).pressEnter();
        passwordInput.sendKeys(password);
        submit.submit();
        return this;
    }

    @Step("Клик по кнопке Регистрация")
    public LoginPage registration() {
        registration.shouldBe(visible).click();
        return this;
    }
}
