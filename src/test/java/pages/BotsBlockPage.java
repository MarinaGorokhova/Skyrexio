package pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.switchTo;

public class BotsBlockPage {
    private final SelenideElement BUTTON_ADD_BOT = $x("//button[text()='Добавить бота']");
    private final SelenideElement TITLE_FORM_ADD_BOT = $x("//h2[text()='Выберите тип бота']");
    private final SelenideElement TITLE_ALERT_BOT = $x("//h1[text()='Алерт Бот']");
    private final SelenideElement BUTTON_CREATE = $x("//button[text()='Создать']");
    private final SelenideElement ENTERING_BOT_NAME = $x("//input[@placeholder='Введите новое имя']");
    private final SelenideElement BUTTON_CONFIRM = $x("//button[text()='Confirm']");
    private final String iframeTitle = "Financial Chart";

    @Step("Получить заголовок нового бота с именем '{botName}' ")
    public SelenideElement titleNewBot(String botName) {
        return $x("//h2[text()='" + botName + "']");
    }

    @Step("Дождаться видимости заголовка нового бота с именем '{botName}'")
    public void waitForTitleNewBot(String botName) {
        titleNewBot(botName).shouldBe(visible).should(Condition.text(botName), Duration.ofSeconds(10));
    }

    @Step("Получить текст заголовка нового бота с именем '{botName}'")
    public String getTitleNewBotText(String botName) {
        waitForTitleNewBot(botName);
        return titleNewBot(botName).text();
    }

    @Step("Клик на кнопку Добавить бота")
    public BotsBlockPage clickButton() {
        BUTTON_ADD_BOT.should(Condition.exist).shouldBe(visible).click();
        return this;
    }

    @Step("Дождаться видимости заголовка Выберите тип бота")
    public BotsBlockPage titleFormAddBot() {
        TITLE_FORM_ADD_BOT.should(Condition.exist).shouldBe(visible);
        return this;
    }

    @Step("Клик на заголовок в блоке Алерт Бот")
    public BotsBlockPage clickTitleAlertBot() {
        TITLE_ALERT_BOT.should(Condition.exist).shouldBe(visible).click();
        return this;
    }

    @Step("Клик на кнопку Создать")
    public BotsBlockPage clickButtonCreate() {
        BUTTON_CREATE.should(Condition.exist).shouldBe(visible).click();
        return this;
    }

    @Step("Дождаться видимости поля для ввода имени бота")
    public BotsBlockPage enterBotName(String botName) {
        ENTERING_BOT_NAME.shouldBe(Condition.visible).setValue(botName);
        return this;
    }

    @Step("Клик на кнопку Confirm")
    public BotsBlockPage clickButtonConfirm() {
        BUTTON_CONFIRM.should(Condition.exist).shouldBe(visible).click();
        return this;
    }

    @Step("Переключение контекста драйвера на нужный iframe с графиком биржи Binance")
    public BotsBlockPage switchToTradingViewIframe() {
        waitForIframeToBeVisible();
        switchTo().frame($x("//iframe[@title='" + iframeTitle + "']"));
        return this;
    }

    @Step("Ожидание пока iframe станет видимым на странице")
    public BotsBlockPage waitForIframeToBeVisible() {
        $x("//iframe[@title='" + iframeTitle + "']").shouldBe(visible, Duration.ofSeconds(30));
        return this;
    }

    @Step("Возврат в основной (родительский) контент страницы")
    public BotsBlockPage switchToDefaultContent() {
        switchTo().defaultContent();
        return this;
    }
}
