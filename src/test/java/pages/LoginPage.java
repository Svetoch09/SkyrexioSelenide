package pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;
import tests.BaseTest;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class LoginPage {
    private final String USER_EMAIL_XPATH = "//input[contains(@placeholder, 'Email')]";
    private final SelenideElement userEmail = $x(USER_EMAIL_XPATH);
    private final By USER_PASSWORD = By.xpath("//input[@placeholder = 'Password']");
    private final SelenideElement userPassword = $(USER_PASSWORD);
    private final SelenideElement submitButton = $("button[type='submit']");

    public LoginPage openPage() {
        open("/login");
        return this;
    }

    public LoginPage inputLogin(String username, String password) {
        userEmail.shouldBe(visible).setValue(username);
        userPassword.setValue(password);
        return this;
    }

    public HomePage submit() {
        submitButton.shouldBe(visible).click();
        return new HomePage();
    }
}