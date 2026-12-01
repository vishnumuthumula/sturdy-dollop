package ComOpenCartQaUtils;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.bouncycastle.cert.dane.DANECertificateFetcher;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import javax.print.DocFlavor;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.Date;

public class Utilities {

    public final static int IMPLICIT_WAIT_TIME = 10;
    public final static int PAGE_LOAD_TIMEOUT = 10;
    public static String generateTimeStamp(){
        Date date = new Date();
        return date.toString().replace(" ", "_").replace(":","_");
    }

    public static String captureScreenShot(WebDriver driver, String testName){

        File srcFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        String destinationScreenShotPath = "/Users/vishnuvardhanmuthumula/Desktop/AllDocs/IdeaProjects/OpenCartE2EAutomation/ScreenShots/"+testName+ Utilities.generateTimeStamp()+
                ".png";

        try {
            FileUtils.copyFile(srcFile,new File( destinationScreenShotPath));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return destinationScreenShotPath;

    }

    public static Object[][] getTestDataFromExcel(String sheetName){


        XSSFWorkbook xssfWorkbook = null;

        File file = new File("/Users/vishnuvardhanmuthumula/Desktop/AllDocs/IdeaProjects/OpenCartE2EAutomation/src/main/java/ComOpenCartQATestData/TestData.xlsx");
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            xssfWorkbook = new XSSFWorkbook(fileInputStream);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        XSSFSheet sheet = xssfWorkbook.getSheet(sheetName);
        int rows = sheet.getLastRowNum();
        int cols = sheet.getRow(1).getLastCellNum();

        Object[][] data= new Object[rows][cols];
        for(int i=0; i<rows ; i++){
            XSSFRow row = sheet.getRow(i + 1);
            for(int j =0; j<cols;j++){
                XSSFCell cell = row.getCell(j);
                CellType cellType = cell.getCellType();

                switch (cellType){
                    case STRING:
                        data[i][j] = cell.getStringCellValue();
                        break;

                    case NUMERIC:
                        data[i][j] = Integer.toString((int)cell.getNumericCellValue());
                        break;

                    case BOOLEAN:
                        data[i][j] = cell.getBooleanCellValue();
                        break;

                }
            }
        }

        return data;
    }
}
