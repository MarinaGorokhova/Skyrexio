package tests.parent;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.Step;
import io.qameta.allure.testng.AllureTestNg;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import pages.*;
import utils.PropertyReader;
import utils.TestListener;

import static com.codeborne.selenide.WebDriverRunner.clearBrowserCache;

@Listeners({AllureTestNg.class, TestListener.class})
public class BaseTest {
    protected LoginPage loginPage;
    protected HomePage homePage;
    protected RegistrationPage registrationPage;
    protected BotsPage botsPage;
    protected BotsBlockPage botsBlockPage;
    protected String user;
    protected  String password;
    protected String baseUrl;

    @BeforeMethod
    public void setUp() {
        user = PropertyReader.getProperty("skyrexio.user");
        password = PropertyReader.getProperty("skyrexio.password");
        baseUrl = PropertyReader.getProperty("skyrexio.url");
        Configuration.browser = "chrome";
        Configuration.headless = false;
        Configuration.timeout = 30000;
        Configuration.baseUrl = baseUrl;
        Configuration.browserSize = "1920*1080";
        Configuration.holdBrowserOpen = true;
        loginPage = new LoginPage(user, password);
        homePage = new HomePage();
        registrationPage = new RegistrationPage();
        botsPage = new BotsPage();
        botsBlockPage = new BotsBlockPage();
    }

    @Step("Закрытие браузера")
    @AfterMethod
    public void closeWind() {
        clearBrowserCache();
        Selenide.closeWebDriver();
    }
}
