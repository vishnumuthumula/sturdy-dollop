package comOpenCartQATests;

import ComOpenCartQaUtils.Utilities;
import comOpenCartQAPages.AccountPage;
import comOpenCartQAPages.AccountRegistrationSuccessPage;
import comOpenCartQAPages.HomePage;
import comOpenCartQAPages.LoginPage;
import comOpenCartQaBase.Base;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;
import java.util.Date;

import static ComOpenCartQaUtils.Utilities.getTestDataFromExcel;

@Ignore
public class LoginTest extends Base {

    LoginPage loginPage;
    AccountPage accountPage;

    public LoginTest(){

        ///Code to access the properties file
        super();
    }

    public WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp(){

        driver = initBrowser(properties.getProperty("browser"));
        HomePage homePage = new HomePage(driver);
        homePage.clickOnMyAccountDropDown();
        loginPage = homePage.clickOnLoginButton();

    }

    @Test(priority = 1,dataProvider = "loginTestDataProvider")
    public void verifyLoginWith_ValidCredentials(String Email, String Password){

        accountPage = loginPage.Login(Email, Password);
        Assert.assertTrue(accountPage.isDisplayed_EditYourAccountInformationOption());
    }

    @DataProvider
    public Object[][] loginTestDataProvider(){
        Object[][] data = Utilities.getTestDataFromExcel("LoginTest");
        return data;

    }
    @Test(priority = 2)
    public void verifyLoginWith_InvalidCredentials(){

        accountPage = loginPage.Login("xadal89069"+Utilities.generateTimeStamp()+"@emailkeep12.com", testDataProperties.getProperty("invalidPwd"));
        Assert.assertEquals(loginPage.invalidEmailOrPassword_Msg(),"Warning: No match for E-Mail Address and/or Password.");
    }
    @Test(priority = 3)
    public void verifyLoginWith_InvalidEmail_ValidPwd(){

        accountPage = loginPage.Login("xadal89069"+Utilities.generateTimeStamp()+"@emailkeep12.com", properties.getProperty("validPwd"));
        Assert.assertEquals(loginPage.invalidEmailOrPassword_Msg(),"Warning: No match for E-Mail Address and/or Password.");
    }

    @Test(priority = 4)
    public void verifyLoginWith_ValidEmail_InvalidPwd(){

        accountPage = loginPage.Login(properties.getProperty("validEmail"), testDataProperties.getProperty("invalidPwd"));
        Assert.assertEquals(loginPage.invalidEmailOrPassword_Msg(),"Warning: No match for E-Mail Address and/or Password.");


    }

    @Test(priority = 5)
    public void loginWithoutCredentials() {

        accountPage = loginPage.clickLogin();

        Assert.assertEquals(loginPage.invalidEmailOrPassword_Msg(),"Warning: No match for E-Mail Address and/or Password.");

    }

    @AfterMethod
    public void tearDown(){
       driver.quit();
    }
}
