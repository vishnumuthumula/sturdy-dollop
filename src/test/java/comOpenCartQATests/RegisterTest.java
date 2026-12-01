package comOpenCartQATests;

import ComOpenCartQaUtils.Utilities;
import comOpenCartQAPages.AccountRegistrationSuccessPage;
import comOpenCartQAPages.HomePage;
import comOpenCartQAPages.RegisterPage;
import comOpenCartQaBase.Base;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;


public class RegisterTest extends Base {

    RegisterPage registerPage;
    AccountRegistrationSuccessPage accountRegistrationSuccessPage;
    public RegisterTest(){
        super();
    }

    public WebDriver driver;

    @BeforeMethod
    public void setUp(){

        driver= initBrowser(properties.getProperty("browser"));
        HomePage homePage = new HomePage(driver);
        registerPage = homePage.naviagteToRegisterPage();

        
    }
    @Test(priority = 1)
    public void Verify_registeringAccountWith_OnlyMandatoryFields(){

       accountRegistrationSuccessPage = registerPage.registerWithMandatoryields(testDataProperties.getProperty("firstname"),testDataProperties.getProperty("lastname"),"ciyac99347"+ Utilities.generateTimeStamp() +"@jysnk.com",testDataProperties.getProperty("input-telephone"),properties.getProperty("validPwd"));
       Assert.assertEquals(accountRegistrationSuccessPage.actualAccountCreationTextMsg(),"Your Account Has Been Created!");

          
    }

    @Test(priority = 2)
    public void Verify_registeringAccountWith_AllFields(){

        accountRegistrationSuccessPage = registerPage.registerWithAllFields(testDataProperties.getProperty("firstname"),testDataProperties.getProperty("lastname"),"ciyac99347"+ Utilities.generateTimeStamp() +"@jysnk.com",testDataProperties.getProperty("input-telephone"),properties.getProperty("validPwd"));
        Assert.assertEquals(accountRegistrationSuccessPage.actualAccountCreationTextMsg(),"Your Account Has Been Created!");

    }

    @Test(priority = 3)
    public void Verify_registeringAccountWith_ExistingEmail(){

        accountRegistrationSuccessPage = registerPage.registerWithAllFields(testDataProperties.getProperty("firstname"),testDataProperties.getProperty("lastname"),testDataProperties.getProperty("existing_email"),testDataProperties.getProperty("input-telephone"),properties.getProperty("validPwd"));
        Assert.assertEquals(registerPage.msgexistingEmailWarning(), "Warning: E-Mail Address is already registered!");

          
    }

    @Test(priority = 4)
    public void Verify_registeringAccount_Without_FillingMandatoryFields(){

        registerPage.clickSubmitButton();

        Assert.assertEquals(registerPage.getPrivacyPolicyWarning(), testDataProperties.getProperty("privacyPolicyWarning"));

        Assert.assertEquals(registerPage.getFirstNameWarning(),testDataProperties.getProperty("firstNameWarning"));

        Assert.assertEquals(registerPage.getLastNameWarning(),testDataProperties.getProperty("LastNameWarning"));

        Assert.assertEquals(registerPage.getEmailWarning(),testDataProperties.getProperty("emailWarning"));

        Assert.assertEquals(registerPage.getTelephoneWarning(),testDataProperties.getProperty("telephoneWarning"));

        Assert.assertEquals(registerPage.getPasswordWarning(),testDataProperties.getProperty("passWordWarning"));

    }

    @AfterMethod
    public void tearDown(){
        driver.quit();
    }

}
