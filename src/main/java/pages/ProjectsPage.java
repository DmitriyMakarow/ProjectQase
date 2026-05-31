package pages;

import org.openqa.selenium.WebDriver;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class ProjectsPage {

    WebDriver driver;

    public ProjectsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openPage() {
        open("/projects");
    }


    public void createProject(String name, String code) {
        $(byText("Create new project")).click();
        $("#project-name").setValue(name);
        $("#project-code").setValue(code);
        $(byText("Create project")).click();
    }


    public void deleteProject(String projectName) {
        $(byText(projectName))
                .ancestor("tr")
                .find("button[aria-label='Open action menu']")
                .click();
        $("[data-testid=remove]").click();
        $x("//span[text()='Delete project']").click();
    }
}
