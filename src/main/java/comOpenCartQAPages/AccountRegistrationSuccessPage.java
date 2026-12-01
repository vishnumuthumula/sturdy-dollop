package comOpenCartQAPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountRegistrationSuccessPage {

    WebDriver driver;
    public AccountRegistrationSuccessPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//div[@id='content']/h1")
    private WebElement actualAccountCreationText;

    public String actualAccountCreationTextMsg(){
       String msg_actualAccountCreationText = actualAccountCreationText.getText();
       return msg_actualAccountCreationText;
    }
}
