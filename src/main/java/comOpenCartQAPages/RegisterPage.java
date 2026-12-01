package comOpenCartQAPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {

    WebDriver driver;
    public RegisterPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }


    @FindBy(name = "firstname")
    private WebElement firstName;

    @FindBy(name = "lastname")
    private WebElement lastName;

    @FindBy(name = "email")
    private WebElement email;

    @FindBy(id = "input-telephone")
    private WebElement telePhone;

    @FindBy(id = "input-password")
    private WebElement passWord;

    @FindBy(id = "input-confirm")
    private WebElement confirmPassord;

    @FindBy(xpath = "//input[@type='checkbox']")
    private WebElement checkBox;

    @FindBy(xpath = "//input[@type='submit']")
    private WebElement submitButton;

    @FindBy(xpath = "//input[@name='newsletter'][@value='1']")
    private WebElement newsLetter;

    @FindBy(xpath = "//div[@class=\"alert alert-danger alert-dismissible\"]")
    private WebElement privacyPolicyWarning;

    @FindBy(xpath = "(//div[@class=\"text-danger\"])[1]")
    private WebElement firstNameWarning;

    @FindBy(xpath ="(//div[@class=\"text-danger\"])[2]" )
    private WebElement lastNameWarning;

    @FindBy(xpath ="(//div[@class=\"text-danger\"])[3]" )
    private WebElement emailWarning;

    @FindBy(xpath ="(//div[@class=\"text-danger\"])[4]" )
    private WebElement telephoneWarning;

    @FindBy(xpath ="(//div[@class=\"text-danger\"])[5]" )
    private WebElement passwordWarning;

    @FindBy(xpath = "//div[@class='alert alert-danger alert-dismissible']")
    private WebElement existingEmailWarning;



    public void enterFirstName(String firstname){

        firstName.sendKeys(firstname);

    }

    public void enterLastName(String lastname){

        lastName.sendKeys(lastname);
    }

    public void enterEmail(String Email){

        email.sendKeys(Email);
    }


    public void enterTelePhone(String Telephone){
        telePhone.sendKeys(Telephone);
    }


    public void enterPassword(String Password){

        passWord.sendKeys(Password);
    }

    public void confirmPassword(String Password){

        confirmPassord.sendKeys(Password);
    }

    public void clickCheckBox(){

        checkBox.click();
    }

    public AccountRegistrationSuccessPage clickSubmitButton(){

        submitButton.click();
        return new AccountRegistrationSuccessPage(driver);
    }

    public void selectNewsLetter(){
        newsLetter.click();
    }


    public AccountRegistrationSuccessPage registerWithMandatoryields(String firstname,String lastname,String Email,String Telephone,String Password ){
        firstName.sendKeys(firstname);
        lastName.sendKeys(lastname);
        email.sendKeys(Email);
        telePhone.sendKeys(Telephone);
        passWord.sendKeys(Password);
        confirmPassord.sendKeys(Password);
        checkBox.click();
        submitButton.click();
        return new AccountRegistrationSuccessPage(driver);


    }

    public AccountRegistrationSuccessPage registerWithAllFields(String firstname,String lastname,String Email,String Telephone,String Password ){
        firstName.sendKeys(firstname);
        lastName.sendKeys(lastname);
        email.sendKeys(Email);
        telePhone.sendKeys(Telephone);
        passWord.sendKeys(Password);
        confirmPassord.sendKeys(Password);
        checkBox.click();
        newsLetter.click();
        submitButton.click();
        return new AccountRegistrationSuccessPage(driver);


    }







    public String getPrivacyPolicyWarning(){
        String privacyPolicyWarningMsg = privacyPolicyWarning.getText();
        return privacyPolicyWarningMsg;
    }


    public String getFirstNameWarning(){
        String firstNameWarningMsg = firstNameWarning.getText();
        return firstNameWarningMsg;
    }


    public String getLastNameWarning(){
        String lastNameWarningMsg = lastNameWarning.getText();
        return lastNameWarningMsg;
    }


    public String getEmailWarning(){
        String emailWarningMsg = emailWarning.getText();
        return emailWarningMsg;
    }

    public String getTelephoneWarning(){
        String telephoneWarningMsg = telephoneWarning.getText();
        return telephoneWarningMsg;
    }

    public String getPasswordWarning(){
        String passwordWarningMsg = passwordWarning.getText();
        return passwordWarningMsg;
    }

    public String msgexistingEmailWarning(){
        String existingEmailWarningMsg = existingEmailWarning.getText();
        return existingEmailWarningMsg;
    }













}
