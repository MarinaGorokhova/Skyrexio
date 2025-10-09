package tests;

import io.qameta.allure.*;
import org.testng.annotations.Test;
import tests.parent.BaseTest;

public class LoginTest extends BaseTest {

    @Severity(SeverityLevel.BLOCKER)
    @Owner("Gorokhova Marina")
    @TmsLink("")
    @Step("Авторизация")
    @Test
    public void projectLogin() {
        loginPage.openPage()
                .login();
        homePage.homePageLoaded();
    }

    @Severity(SeverityLevel.BLOCKER)
    @Owner("Gorokhova Marina")
    @TmsLink("")
    @Step("Переход на страницу регистрации")
    @Test
    public void switchingToRegistration() {
        loginPage.openPage()
                .registration();
        registrationPage.registrationPageLoaded();
    }
}
