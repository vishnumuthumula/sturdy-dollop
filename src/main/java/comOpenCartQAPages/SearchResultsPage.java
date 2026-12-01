package comOpenCartQAPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import javax.print.DocFlavor;

public class SearchResultsPage {

    WebDriver driver;

    public SearchResultsPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(linkText = "HP LP3065")
    private WebElement searchResultHPProduct;

    @FindBy(xpath = "//div[@id='content']/h2/following-sibling::p")
    private WebElement searchResultUnListedProduct;

    public String displaySearchResultHPProduct(){

        String msgSearchResultHPProduct = searchResultHPProduct.getText();
        return msgSearchResultHPProduct;

    }

    public String displaySearchResultUnListedProduct(){

        String msgsearchResultUnListedProduct = searchResultUnListedProduct.getText();
        return msgsearchResultUnListedProduct;

    }

}
