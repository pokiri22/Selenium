package Utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.awt.*;
import java.io.File;
import java.io.IOException;

public class XtentReport implements ITestListener {
    public XtentReport()
    {

    }
    public ExtentSparkReporter spark;
    public ExtentReports report;
    public ExtentTest test;
    Logger log = LogManager.getLogger(XtentReport.class);
    String path;
    @Override
    public void onStart(ITestContext context) {
        path = System.getProperty("user.dir")+"/reports/first.html";
        ExtentSparkReporter spark = new ExtentSparkReporter(path);
        spark = new ExtentSparkReporter(path);
        spark.config().setDocumentTitle("SatyaExtent Document Title");
        spark.config().setTheme(Theme.DARK);
        report = new ExtentReports();
        report.attachReporter(spark);
        log.info(" process is started ");
    }
    public void onTestSuccess(ITestResult result) {
        test = report.createTest("the test case passed : "+result.getName());
        test.log(Status.PASS,"Test case is succeded : "+result.getName());
        log.info(" test case is passed "+result.getName());
    }
    public void onTestFailure(ITestResult result) {
        test = report.createTest("the test case failed : "+result.getName());
        test.log(Status.PASS,"Test case is Failed Due to  : "+result.getName());
        log.info(" test case is Failed "+result.getName());
    }
    public void onTestSkipped(ITestResult result) {
        test = report.createTest("the test case is skipped : "+result.getName());
        test.log(Status.PASS,"Test case is Skipped due to  : "+result.getName());
        log.info(" test case is Skipped "+result.getName());
    }
    @Override
    public void onFinish(ITestContext context) {
        try {
            Desktop.getDesktop().browse(
                    new File(System.getProperty("user.dir")
                            + "/reports/first.html").toURI()
            );
        } catch (IOException e) {
            e.printStackTrace();
        }
        log.info(" Process is Finished ");
    }
}
