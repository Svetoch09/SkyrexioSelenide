package pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;

public class HomePage {
    final SelenideElement title = $x("//h2[text()='Statistics']");
    final SelenideElement botsMenuButton = $x("//button[contains(., 'Bots')]");
    final SelenideElement tradingDiaryLink = $("a[href='/trading-bots/trading-diary']");

    public TradingDiaryPage openTradingDiary() {
        botsMenuButton.shouldBe(Condition.visible).hover();
        tradingDiaryLink.shouldBe(Condition.visible).click();
        return new TradingDiaryPage();
    }

    public void checkTitle() {
        title.shouldBe(Condition.visible);
    }
}