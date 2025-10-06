package tests;

import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

/**
 * The test checks the color of the active "Month" button changes.
 */

public class ButtonColourTest extends BaseTest {

    private static final String EXPECTED_GREEN_COLOR = "rgba(46, 205, 153, 1)";

    @Test
    public void monthButtonColorChangeTest() {
        homePage = loginPage.openPage()
                .inputLogin(username, password)
                .submit();

        tradingDiaryPage = homePage.openTradingDiary();

        tradingDiaryPage.clickMonth();

        assertEquals(tradingDiaryPage.getButtonColor(), EXPECTED_GREEN_COLOR, "Month button did not change its colour");
    }
}