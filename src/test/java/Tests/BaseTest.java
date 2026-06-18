package Tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.HashMap;
import java.util.Map;

public class BaseTest {

    WebDriver driver;

    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();

//      Disable password manager
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-infobars");
        options.addArguments("--disable-extensions");
//        options.addArguments("--incognito");

//      Run in headless mode
        options.addArguments("--headless=new");

//      Accept insecure certificates
        options.setAcceptInsecureCerts(true);

        driver = new ChromeDriver(options);

//      Maximize the window
        driver.manage().window().maximize();


        driver.get("");
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}
