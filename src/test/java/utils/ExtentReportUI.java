package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportUI {
    private static ExtentReports extent;

    public static ExtentReports getInstance() {
        if (extent == null) {
            String reportPath = System.getProperty("user.dir") + "/reports/UI_Report.html";
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);

            sparkReporter.config().setTheme(Theme.DARK);
            sparkReporter.config().setDocumentTitle("LMS B2B UI Automation Report");
            sparkReporter.config().setReportName("UI Test Execution Report");

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);

            extent.setSystemInfo("Tester", "Yedija");
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Module", "UI Frontend");
            extent.setSystemInfo("Browser", "Chrome");
            extent.setSystemInfo("Operating System", "Windows");
            extent.setSystemInfo("UI Base URL", "https://gist.github.com");
        }
        return extent;
    }
}