package comOpenCartQAPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    WebDriverWait wait;
    WebDriver driver;
    @FindBy(xpath = "//input[@id='input-email']")
    private WebElement emailAddressField;

    @FindBy(id = "input-password")
    private WebElement passWordFiled;

    @FindBy(xpath = "//input[@value='Login']")
    private WebElement loginButton;

    @FindBy(xpath = "//div[contains(@class,\"alert-danger\")]")
    private WebElement invalidEmailOrPassword;


    public LoginPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void enterEmailAddress(String emailAddress){
        emailAddressField.sendKeys(emailAddress);
    }

    public void enterPassword(String password){
        passWordFiled.sendKeys(password);
    }

    public AccountPage clickLogin(){
       loginButton.click();
       return new AccountPage(driver);
    }


    public AccountPage Login(String emailAddress, String password){
        emailAddressField.sendKeys(emailAddress);
        passWordFiled.sendKeys(password);
        loginButton.click();
        return new AccountPage(driver);

    }

    public String invalidEmailOrPassword_Msg(){
        String warningMsg = invalidEmailOrPassword.getText();
        return warningMsg;
    }

}
