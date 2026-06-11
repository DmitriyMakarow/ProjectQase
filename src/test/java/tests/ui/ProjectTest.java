package tests.ui;

import org.testng.annotations.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;

public class ProjectTest extends BaseTest {

    @Test
    public void checkCreateProject() {
        loginPage.openPage()
                .login(email, password)
                .createProject("testNewProject", "test");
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
