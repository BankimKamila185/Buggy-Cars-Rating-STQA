package com.stqa.buggy.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.stqa.buggy.base.BaseTest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class ExtentTestListener implements ITestListener {
    private static final Logger LOG = LogManager.getLogger(ExtentTestListener.class);
    private static final ExtentReports EXTENT = createExtent();
    private static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();

    private static ExtentReports createExtent() {
        ExtentReports extent = new ExtentReports();
        extent.attachReporter(new ExtentSparkReporter("target/extent-reports/ExtentReport.html"));
        return extent;
    }

    private String saveScreenshot(String name) {
        WebDriver driver = BaseTest.getDriver();
        if (driver == null) return null;
        try {
            Path dir = Paths.get("target", "screenshots");
            Files.createDirectories(dir);
            String fileName = name + "_" + System.currentTimeMillis() + ".png";
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(src.toPath(), dir.resolve(fileName), StandardCopyOption.REPLACE_EXISTING);
            return "../screenshots/" + fileName;
        } catch (Exception e) {
            LOG.error("Screenshot failed for {}", name, e);
            return null;
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        String name = result.getMethod().getMethodName();
        LOG.info("START: {}", name);
        TEST.set(EXTENT.createTest(name, result.getMethod().getDescription()));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String name = result.getMethod().getMethodName();
        LOG.info("PASS: {}", name);
        TEST.get().log(Status.PASS, "Passed");
        String img = saveScreenshot(name + "_PASS");
        if (img != null) TEST.get().addScreenCaptureFromPath(img);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String name = result.getMethod().getMethodName();
        LOG.error("FAIL: {}", name, result.getThrowable());
        TEST.get().log(Status.FAIL, result.getThrowable());
        String img = saveScreenshot(name + "_FAIL");
        if (img != null) TEST.get().addScreenCaptureFromPath(img);
    }

    @Override
    public void onFinish(ITestContext context) {
        EXTENT.flush();
    }
}
