package pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;

public class TradingDiaryPage {

    final SelenideElement pageTitle = $x("//h2[text() = 'Trading diary']");

    private final SelenideElement weekButton = $x("//button[text()='Week']");
    private final SelenideElement monthButton = $x("//button[text()='Month']");
    private final SelenideElement threeMonthsButton = $x("//button[text()='3 months']");


    public void clickWeek() {
        weekButton.shouldBe(Condition.visible).click();
    }

    public void clickMonth() {
        monthButton.shouldBe(Condition.visible).click();
    }

    public void clickThreeMonths() {
        threeMonthsButton.shouldBe(Condition.visible).click();
    }

    public void checkTitle() {
        pageTitle.shouldBe(Condition.visible).shouldHave(Condition.text("Trading diary"));
    }

    public String getButtonColor() {
        return monthButton.shouldBe(Condition.visible).getCssValue("color");
    }
}