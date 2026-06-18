package Tests;

import PageObjects.LoginPage;
import Utils.DataFaker;
import org.junit.jupiter.api.Test;

import static Data.Credentials.*;

public class LoginTest extends BaseTest {

    LoginPage loginPage;

    @Test
    public void loginTest() {
        loginPage = new LoginPage(driver);
        loginPage.typeUsername(DataFaker.generateUsername());



    }
}
