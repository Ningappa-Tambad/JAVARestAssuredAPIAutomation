package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import lombok.experimental.Helper;

import java.io.File;
import java.io.IOException;

public class ExtentReport {

    public static ExtentReports extentreport = null;

    public static ExtentTest extentlog;

public static void initialize(String path) throws IOException {
    if (extentreport == null) {
        ExtentSparkReporter spark = new ExtentSparkReporter(path);
        System.out.println("Config file exists: "
                + new File(System.getProperty("user.dir")
                + "/resources/Extent-config.xml").exists());

        spark.loadXMLConfig(new File(
                System.getProperty("user.dir")
                        + File.separator + "/resources/Extent-config.xml"));

        extentreport = new ExtentReports();
        extentreport.attachReporter(spark);

        extentreport.setSystemInfo("Host Name", System.getProperty("user.name"));
        extentreport.setSystemInfo("Environment", "QA");
        extentreport.setSystemInfo("OS", "Windows");
    }
}

}
