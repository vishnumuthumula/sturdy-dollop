package ComOpenCartQaUtils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class ExtentReportUtil {

    public static File extentReportFile;

    public static ExtentReports generateExtentReport(){

        ExtentReports extentReports = new ExtentReports();
        extentReportFile = new File("/Users/vishnuvardhanmuthumula/Desktop/AllDocs/IdeaProjects/OpenCartE2EAutomation/src/testOutPut/ExtentReports/extentReport_"+Utilities.generateTimeStamp()+".html");
        ExtentSparkReporter extentSparkReporter = new ExtentSparkReporter(extentReportFile);
        extentSparkReporter.config().setTheme(Theme.DARK);
        extentSparkReporter.config().setReportName("OpenCart Automation Report");
        extentSparkReporter.config().setDocumentTitle("Open Cart Automation");
        extentSparkReporter.config().setTimeStampFormat("dd/MM/yyy hh:mm:ss");

        extentReports.attachReporter(extentSparkReporter);

        Properties configProperties = new Properties();

        File file = new File("/Users/vishnuvardhanmuthumula/Desktop/AllDocs/IdeaProjects/OpenCartE2EAutomation/src/main/java/comOpenCartQAConfig/Config.properties");
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            configProperties.load(fileInputStream);
        }
        catch (Throwable e){
            e.printStackTrace();
        }

        extentReports.setSystemInfo("App URL",configProperties.getProperty("url") );
        extentReports.setSystemInfo("Browser",configProperties.getProperty("browser") );
        extentReports.setSystemInfo("Email",configProperties.getProperty("validEmail"));
        extentReports.setSystemInfo("Password",configProperties.getProperty("validPwd"));
        extentReports.setSystemInfo("OperatingSystem",System.getProperty("os.version"));
        extentReports.setSystemInfo("UserName",System.getProperty("user.name"));
        extentReports.setSystemInfo("JavaVersion",System.getProperty("java.version"));

        return extentReports;





    }
}
