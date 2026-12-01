package comOpenCartQATests;

import comOpenCartQAPages.HomePage;
import comOpenCartQAPages.SearchResultsPage;
import comOpenCartQaBase.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

@Ignore
public class SearchTest extends Base {

    SearchResultsPage searchResultsPage;
    HomePage homePage;
    public SearchTest(){
        super();
    }

    public WebDriver driver;

    @BeforeMethod
    public void setUp(){
        driver = initBrowser(properties.getProperty("browser"));
        homePage = new HomePage(driver);
    }

    @Test(priority = 1)
    public void  verify_Searching_ListedProduct(){

        homePage.enterTextInToSearchBox(testDataProperties.getProperty("listedProduct"));
        searchResultsPage = homePage.clickSearchButton();

        Assert.assertEquals(searchResultsPage.displaySearchResultHPProduct(), "HP LP3065", testDataProperties.getProperty("verify_Searching_ListedProduct_Msg"));

    }

    @Test(priority = 2)
    public void  verify_Searching_Un_ListedProduct(){

        homePage.enterTextInToSearchBox(testDataProperties.getProperty("unListedProduct"));
        searchResultsPage = homePage.clickSearchButton();

        Assert.assertEquals(searchResultsPage.displaySearchResultUnListedProduct(),testDataProperties.getProperty("verify_Searching_Un_ListedProduct_Msg"));

    }

    @Test(priority = 3)
    public void  verify_Searching_Without_AnyProduct(){

        searchResultsPage = homePage.clickSearchButton();

        Assert.assertEquals(searchResultsPage.displaySearchResultUnListedProduct(),testDataProperties.getProperty("verify_Searching_Without_AnyProduct_Msg"));

    }

    @AfterMethod
    public void tearDown(){
        driver.quit();
    }
}
