package tests;

import org.testng.annotations.Test;

public class TradingDiaryTest extends BaseTest {

    /**
     * The test checks successful login and transition to the "Trading Diary" page.
     */
    @Test
    public void navigateToTradingDiaryTest() {
        homePage = loginPage.openPage()
                .inputLogin(username, password)
                .submit();

        tradingDiaryPage = homePage.openTradingDiary();

        tradingDiaryPage.checkTitle();
    }
}