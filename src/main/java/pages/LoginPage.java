package pages;

import org.openqa.selenium.WebDriver;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selectors.shadowCss;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public LoginPage openPage() {
        open("/login");
        $(shadowCss("#accept", "#usercentrics-cmp-ui")).click();
        return this;
    }

    public ProjectsPage login(String email, String password) {
        $("[name=email]").setValue(email);
        $("[name=password]").setValue(password);
        $(byText("Sign in")).click();
        return new ProjectsPage(driver);
    }
}
