package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProfilePage extends BaseTest {

    public ProfilePage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(linkText = "Log out")
    public WebElement logOutButton;

    @FindBy(className = "has-text-align-center")
    public WebElement loginMessage;

    //-----------------------------------------------

    public void clickOnLogoutButton() {
        logOutButton.click();
    }

    public String loginMessageText() {
        return loginMessage.getText();
    }

}
