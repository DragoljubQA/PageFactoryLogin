package Base;

import Pages.HomePage;
import Pages.LoginPage;
import Pages.PracticePage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;

public class BaseTest {

    public static WebDriver driver;
    public HomePage homePage;
    public PracticePage practicePage;
    public LoginPage loginPage;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
    }

}
