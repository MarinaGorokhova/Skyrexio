package tests;

import io.qameta.allure.*;
import org.testng.annotations.Test;
import tests.parent.BaseTest;

public class BotsMenuTest extends BaseTest {

    @Severity(SeverityLevel.CRITICAL)
    @Owner("Gorokhova Marina")
    @TmsLink("cases/view/2657&group_by=cases:section_id&group_id=1314&group_order=asc&display_deleted_cases=0")
    @Step("Переход на страницу Мои боты")
    @Test
    public void goToMyBots() {
        loginPage.openPage()
                .login();
        homePage.homePageLoaded();
        botsPage.botsHover()
                .myBotsLoaded()
                .botsPageLoaded();
    }
}