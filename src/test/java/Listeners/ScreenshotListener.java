package Listeners;

import Driver.DriverManager;
import Tests.TTABank.TestSignUp;
import io.qameta.allure.Allure;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;

public class ScreenshotListener implements ITestListener {
    private static final Logger logger = LogManager.getLogger(ScreenshotListener.class);
    @Override
    public void onTestStart(ITestResult result) {
        ITestListener.super.onTestStart(result);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ITestListener.super.onTestSuccess(result);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        Object testClass=result.getInstance();
        WebDriver driver= DriverManager.getDriver();
        String methodName=result.getName();
        Calendar calendar=Calendar.getInstance();
        SimpleDateFormat simpleDateFormat=new SimpleDateFormat("dd_MM_yyyy_hh_mm_SS");
        if(driver!=null){
            byte[] screenshotBytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            TakesScreenshot ts =(TakesScreenshot) driver;
            try {
                File srcFile=ts.getScreenshotAs(OutputType.FILE);
                String screenshotPath="FailScreenshot/" + methodName +simpleDateFormat.format(calendar.getTime())+".jpg";
                FileUtils.copyFile(srcFile, new File(screenshotPath));

                org.testng.Reporter.log("<a href='" + screenshotPath + "'> Screenshot</a>");

                // FIXED: Attach screenshot to Allure using InputStream (not file path string)
                Allure.addAttachment(
                        "Screenshot on Failure - " + methodName,
                        "image/png",
                        new ByteArrayInputStream(screenshotBytes),
                        "png");
                logger.info("Screenshot captured for failed test: {} in class: {}", methodName, testClass);
                logger.info("Screenshot saved to: {}", screenshotPath);

            }catch (IOException e){
                throw new RuntimeException(e);
            }catch (Exception e){
                throw new RuntimeException(e);
            }

        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ITestListener.super.onTestSkipped(result);
    }
}
