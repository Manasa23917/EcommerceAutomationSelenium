package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ReportManager {

    public static ExtentReports extent;

    public static ExtentReports getReport() {

        if (extent == null) {

            ExtentSparkReporter spark =
                    new ExtentSparkReporter(
                            "reports/ExtentReport.html");

            spark.config().setReportName(
                    "E-Commerce Automation Report");

            spark.config().setDocumentTitle(
                    "Automation Test Results");

            extent = new ExtentReports();

            extent.attachReporter(spark);
        }

        return extent;
    }
}
