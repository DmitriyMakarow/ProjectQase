package tests.ui;

import adapters.BaseAdapter;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.LoginPage;
import pages.ProjectsPage;
import utils.PropertyReader;

import java.util.HashMap;

import static com.codeborne.selenide.Selenide.closeWebDriver;

public class BaseTest {

    protected WebDriver driver;
    protected LoginPage loginPage;
    protected ProjectsPage projectsPage;
    protected BaseAdapter baseAdapter;
    protected String email = System.getProperty("email", PropertyReader.getProperty("email"));
    protected String password = System.getProperty("password", PropertyReader.getProperty("password"));

    @BeforeMethod
    public void setup() {
        Configuration.browser = "chrome";
        //такой таймаут выбран из-за того, что с vpn очень долго загружается страница
        Configuration.timeout = 60000;
        Configuration.baseUrl = "https://app.qase.io";
        Configuration.clickViaJs = true;
        Configuration.headless = false;
        ChromeOptions options = new ChromeOptions();
        HashMap<String, Object> chromePrefs = new HashMap<>();
        chromePrefs.put("credentials_enable_service", false);
        chromePrefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", chromePrefs);
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-infobars");
        options.addArguments("--start-maximized");
        Configuration.browserCapabilities = options;
        loginPage = new LoginPage(driver);
        projectsPage = new ProjectsPage(driver);
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        closeWebDriver();
    }
}
