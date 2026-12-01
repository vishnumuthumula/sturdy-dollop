package comOpenCartQaBase;

import ComOpenCartQaUtils.Utilities;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class Base {

    WebDriver driver;

    FileInputStream fileInputStream;
    FileInputStream testDataFileInputStream;

    public Properties properties;
    public Properties testDataProperties;

    public  Base(){
        properties = new Properties();
        testDataProperties = new Properties();

        File file  = new File("/Users/vishnuvardhanmuthumula/Desktop/AllDocs/IdeaProjects/OpenCartE2EAutomation/src/main/java/comOpenCartQAConfig/Config.properties");
        File testDataFile  = new File("/Users/vishnuvardhanmuthumula/Desktop/AllDocs/IdeaProjects/OpenCartE2EAutomation/src/main/java/ComOpenCartQATestData/TestData.properties");

        try {
             fileInputStream = new FileInputStream(file);
             testDataFileInputStream = new FileInputStream(testDataFile);
             properties.load(fileInputStream);
             testDataProperties.load(testDataFileInputStream);
        }
        catch (Exception e) {
            System.out.println("Exception " + e);
        }


    }

    public WebDriver initBrowser(String browserName){
        ChromeOptions options = new ChromeOptions();
        options.setBinary("/Applications/Brave Browser.app/Contents/MacOS/Brave Browser");
        options.addArguments("--start-maximized");
        WebDriverManager.chromedriver()
                .browserVersion("157")
                .setup();

        if(browserName.equalsIgnoreCase("Brave")){
            driver = new ChromeDriver(options);
            driver.manage().window().maximize();
        } else if (browserName.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (browserName.equalsIgnoreCase("safari")) {
            driver = new SafariDriver();
            driver.manage().window().maximize();
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Utilities.IMPLICIT_WAIT_TIME));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Utilities.PAGE_LOAD_TIMEOUT));
        driver.get(properties.getProperty("url"));
        return driver;

    }
}
