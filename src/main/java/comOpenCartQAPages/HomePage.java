package comOpenCartQAPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    WebDriverWait wait;
    WebDriver driver;

    public HomePage(WebDriver driver){

        this.driver = driver;

        ///initializes the web elements present in the Home Page,
        ///both the below statements can be used.

        PageFactory.initElements(driver,this);
        //PageFactory.initElements(driver,HomePage.class)

    }
    @FindBy(xpath = "//span[text()='My Account']")
    private WebElement myAccountDropDown;

    @FindBy(linkText = "Login")
    private WebElement myAcc_LoginButton;

    @FindBy(xpath = "//a[text()='Register']")
    private WebElement myAcc_RegisterButton;

    @FindBy(xpath = "//input[@name = 'search']")
    private WebElement searchBox;

    @FindBy(xpath = "//div[@id = 'search']/descendant::button")
    private WebElement searchButton;



    public void clickOnMyAccountDropDown(){
        myAccountDropDown.click();

    }

    public LoginPage clickOnLoginButton(){
        myAcc_LoginButton.click();
        return new LoginPage(driver);
    }

    public RegisterPage clickOnRegiterButton(){
        myAcc_RegisterButton.click();
        return new RegisterPage(driver);

    }

    public void enterTextInToSearchBox(String product){

        searchBox.sendKeys(product);

    }

    public SearchResultsPage clickSearchButton(){
        searchButton.click();
        return new SearchResultsPage(driver);

    }

    public RegisterPage naviagteToRegisterPage(){
        myAccountDropDown.click();
        myAcc_RegisterButton.click();
        return new RegisterPage(driver);

    }

}
