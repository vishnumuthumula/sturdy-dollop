package comOpenCartQAListeners;

import ComOpenCartQaUtils.ExtentReportUtil;
import ComOpenCartQaUtils.Utilities;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Base64;

public class MyListeners implements ITestListener {

    ExtentReports extentReport = ExtentReportUtil.generateExtentReport();;
    ExtentTest extentTest;
    String testName;
    @Override
    public void onStart(ITestContext context) {

        System.out.println("Test Execution is started");
    }

    @Override
    public void onTestStart(ITestResult result) {
        testName = result.getName();
        extentTest = extentReport.createTest(testName);
        extentTest.log(Status.INFO,testName + "Started Executing");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        testName = result.getName();
        extentTest.log(Status.PASS,testName + "Successfully Executed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        testName = result.getName();
        WebDriver driver = null;
        Field field = null;
        try {
            field = result.getTestClass()
                    .getRealClass()
                    .getDeclaredField("driver");

            field.setAccessible(true);

            driver = (WebDriver) field.get(result.getInstance());

        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }

        String destScreenShotPath = Utilities.captureScreenShot(driver,testName);

        try {
            String base64Screenshot = Base64.getEncoder().encodeToString(
                    Files.readAllBytes(Paths.get(destScreenShotPath)));
            extentTest.addScreenCaptureFromBase64String(base64Screenshot,testName);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        extentTest.log(Status.INFO,result.getThrowable());
        extentTest.log(Status.FAIL,testName + "Failed Execution");

    }

    @Override
    public void onTestSkipped(ITestResult result) {
        testName = result.getName();
        extentTest.log(Status.INFO,result.getThrowable());
        extentTest.log(Status.SKIP,testName + "is Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {

        extentReport.flush();

        try {
            Desktop.getDesktop().browse(ExtentReportUtil.extentReportFile.toURI());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
