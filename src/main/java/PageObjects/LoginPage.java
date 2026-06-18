package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;



public class LoginPage extends BasePage{

    @FindBy(css = ".labas")
    private WebElement inputUsername;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void typeUsername(String username) {
        inputUsername.sendKeys(username);
    }
}
