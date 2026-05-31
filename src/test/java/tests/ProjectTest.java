package tests;

import com.codeborne.selenide.Condition;
import org.testng.annotations.Test;
import pages.LoginPage;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selectors.shadowCss;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selenide.$$x;

public class ProjectTest extends BaseTest {

    @Test
    public void checkCreateProject() {
        loginPage.openPage()
                .login(email, password)
                .createProject("testNewProject","test");
        projectsPage.openPage();
        $$x("//a").findBy(text("testNewProject")).shouldBe(visible);
    }


    @Test
    public void checkDeleteProject() {
        loginPage.openPage()
                .login(email, password)
                .deleteProject("testNewProject");
        $x("//a").shouldNotHave(text("testNewProject"));
    }
}
