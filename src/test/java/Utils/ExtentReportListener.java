package Utils;

import com.aventstack.extentreports.ExtentReports;
import org.testng.ISuite;
import org.testng.ISuiteListener;

import java.awt.*;
import java.io.File;

public class ExtentReportListener implements ISuiteListener {
    ExtentReports extent = ExtentReportManager.getReport();

    @Override
    public void onFinish(ISuite suite) {
        extent.flush();
        System.out.println("Extent Report flushed successfully.");

        // Open report in default browser
        try {
            String reportPath = System.getProperty("user.dir") + "/test-output/ExtentReport.html";
            Desktop.getDesktop().browse(new File(reportPath).toURI());
            System.out.println("Extent Report opened in browser.");
        } catch (Exception e) {
            System.err.println("Failed to open Extent Report: " + e.getMessage());
        }
    }
}
