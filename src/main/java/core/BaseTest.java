package core;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import helper.BaseTestHelper;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import utils.ExtentReport;

import java.io.IOException;
import java.lang.reflect.Method;

public class BaseTest
{


    @BeforeSuite
    public void config() throws IOException {
        String folderPath = System.getProperty("user.dir") + "/reports/"
                + BaseTestHelper.TimeStamp();
        BaseTestHelper.createSubFolder(folderPath);

        String reportPath = folderPath + "/API_AutomationReport.html";
        ExtentReport.initialize(reportPath);
    }





    public static ExtentTest extentTest;

        @BeforeMethod(alwaysRun = true)
        public void startTest(Method method)
        {
            extentTest = ExtentReport.extentreport.createTest(method.getName());
        }

        @AfterMethod(alwaysRun = true)
        public void getResult(ITestResult result)
        {
            if (result.getStatus() == ITestResult.SUCCESS)
            {
                extentTest.log(Status.PASS, "Test Case : " + result.getName() + " is passed");
            }
            else if (result.getStatus() == ITestResult.FAILURE)
            {
                extentTest.log(Status.FAIL, "Test Case : " + result.getName() + " is failed");
                extentTest.log(Status.FAIL, "Failure Reason: " + result.getThrowable());
            }
            else if (result.getStatus() == ITestResult.SKIP)
            {
                extentTest.log(Status.SKIP, "Test Case : " + result.getName() + " is skipped");
            }
        }

    //AFTER SUITE CODE

        @AfterSuite(alwaysRun = true)
        public void endReport()
        {
            ExtentReport.extentreport.flush();

        }
}


