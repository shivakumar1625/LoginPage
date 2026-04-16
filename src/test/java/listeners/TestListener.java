package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.DriverFactory;
import org.openqa.selenium.*;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;

public class TestListener implements ITestListener {

    public void onTestFailure(ITestResult result) {
        try {
            String time=new SimpleDateFormat("yyyyMMdd_hhmmss").format(new Date());
            TakesScreenshot ts = (TakesScreenshot) DriverFactory.getDriver();
            File src = ts.getScreenshotAs(OutputType.FILE);
            File dest = new File("screenshots/" + result.getName()+"_"+time +".png");

            FileUtils.copyFile(src, dest);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}