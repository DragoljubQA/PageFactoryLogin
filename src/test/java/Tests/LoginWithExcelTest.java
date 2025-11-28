package Tests;

import Base.BaseTest;
import Pages.HomePage;
import Pages.LoginPage;
import Pages.PracticePage;
import Pages.ProfilePage;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginWithExcelTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://practicetestautomation.com/");

        homePage = new HomePage();
        practicePage = new PracticePage();
        loginPage = new LoginPage();
        profilePage = new ProfilePage();
    }

    @Test(priority = 1)
    public void userCanLogIn() {
        String validUsername = excelReader.getStringData("LoginData", 1, 0);
        String validPassword = excelReader.getStringData("LoginData", 1, 1);

        homePage.clickOnPracticeButton();
        practicePage.clickOnTestLoginPageButton();
        loginPage.inputUsername(validUsername);
        loginPage.inputPassword(validPassword);
        loginPage.clickOnSubmitButton();

        Assert.assertTrue(profilePage.logOutButton.isDisplayed());
        Assert.assertTrue(profilePage.loginMessageText().contains(validUsername));
    }

    @Test(priority = 2)
    public void userCannotLogInWithInvalidUsername() {
        String invalidUsername = excelReader.getStringData("LoginData", 1, 2);
        String validPassword = excelReader.getStringData("LoginData", 1, 1);

        homePage.clickOnPracticeButton();
        practicePage.clickOnTestLoginPageButton();
        loginPage.inputUsername(invalidUsername);
        loginPage.inputPassword(validPassword);
        loginPage.clickOnSubmitButton();

        Assert.assertTrue(loginPage.submitButton.isDisplayed());
        Assert.assertTrue(loginPage.error.isDisplayed());
    }

    @Test(priority = 2)
    public void userCannotLogInWithInvalidPassword() {
        String validUsername = excelReader.getStringData("LoginData", 1, 0);
        String invalidPassword = excelReader.getStringData("LoginData", 1, 3);

        homePage.clickOnPracticeButton();
        practicePage.clickOnTestLoginPageButton();
        loginPage.inputUsername(validUsername);
        loginPage.inputPassword(invalidPassword);
        loginPage.clickOnSubmitButton();

        Assert.assertTrue(loginPage.submitButton.isDisplayed());
        Assert.assertTrue(loginPage.error.isDisplayed());
    }

}
