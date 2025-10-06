package tests;

import Utils.PropertyReader;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.*;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.HomePage;
import pages.LoginPage;
import pages.TradingDiaryPage;

import static com.codeborne.selenide.WebDriverRunner.clearBrowserCache;

public class BaseTest {
    protected LoginPage loginPage;
    protected HomePage homePage;
    protected TradingDiaryPage tradingDiaryPage;
    protected String username;
    protected String password;


    @BeforeMethod
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.headless = false;
        Configuration.timeout = 10000;
        Configuration.baseUrl = "https://test.skyrexio.com";
        //Configuration.holdBrowserOpen = true;
        Configuration.browserSize = "1920x1080";
        loginPage = new LoginPage();
        homePage = new HomePage();
        tradingDiaryPage = new TradingDiaryPage();
        username = PropertyReader.getProperty("valid.username");
        password = PropertyReader.getProperty("valid.password");
        System.out.println("DEBUG: Username from config: [" + username + "]");
        System.out.println("DEBUG: Password from config: [" + password + "]");
    }

    @AfterMethod
    public void closeWindow() {
        clearBrowserCache();
        Selenide.closeWebDriver();
    }
}