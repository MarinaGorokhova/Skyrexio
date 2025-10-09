package tests;

import io.qameta.allure.*;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import tests.parent.BaseTest;

import static org.testng.AssertJUnit.assertEquals;

public class BotsPageTest extends BaseTest {

    @Severity(SeverityLevel.CRITICAL)
    @Owner("Gorokhova Marina")
    @TmsLink("cases/view/2736&group_by=cases:section_id&group_id=1314&group_order=asc&display_deleted_cases=0")
    @Step("Переход на страницу создания нового бота")
    @Test
    public void clickAddBot() {
        loginPage.openPage()
                .login();
        homePage.homePageLoaded();
        botsPage.botsHover()
                .myBotsLoaded()
                .botsPageLoaded();
        botsBlockPage.clickButton()
                .titleFormAddBot();
    }

    @DataProvider(name = "botNames")
    public Object[][] botNames() {
        return new Object[][]{
                {"Bot1"},
        };
    }

    @Severity(SeverityLevel.CRITICAL)
    @Owner("Gorokhova Marina")
    @TmsLink("cases/view/2663&group_by=cases:section_id&group_id=1314&group_order=asc&display_deleted_cases=0")
    @Step("Добавление нового бота")
    @Test(dataProvider = "botNames")
    public void addNewAlertBot(String botName) {
        loginPage.openPage()
                .login();
        homePage.homePageLoaded();
        botsPage.botsHover()
                .myBotsLoaded()
                .botsPageLoaded();
        botsBlockPage.clickButton()
                .titleFormAddBot()
                .clickTitleAlertBot()
                .clickButtonCreate()
                .switchToTradingViewIframe()
                .switchToDefaultContent()
                .enterBotName(botName)
                .clickButtonConfirm();
        String actualTitle = botsBlockPage.getTitleNewBotText(botName);
        assertEquals(actualTitle, botName, botName);
    }
}
