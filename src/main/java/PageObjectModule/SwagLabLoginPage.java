package PageObjectModule;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SwagLabLoginPage {

    @FindBy(xpath = "//input[@id='user-name']") private WebElement Un;
    @FindBy (xpath = "//input[@id='password']") private WebElement Pass;
    @FindBy(xpath = "//input[@id='login-button']")private WebElement LoginBut;

    public SwagLabLoginPage(WebDriver driver)
    {
        PageFactory.initElements(driver,this);
    }

    public void inputSwagusename(String UserName)
    {
        Un.sendKeys(UserName);
    }
    public void inputSwagPass(String Password)
    {
        Pass.sendKeys(Password);
    }
    public void Login()
    {
        LoginBut.click();
    }
}
