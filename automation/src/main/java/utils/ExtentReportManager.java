
package utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

    private static ExtentReports extent;

    public static synchronized ExtentReports getReportInstance() {

        if (extent == null) {

            try {

                // Create report directory
                Path reportDirectory = Paths.get(
                        System.getProperty("user.dir"),
                        "test-output"
                );

                Files.createDirectories(reportDirectory);

                String reportPath = reportDirectory
                        .resolve("ExtentReport.html")
                        .toString();

                // Configure Spark Reporter
                ExtentSparkReporter sparkReporter =
                        new ExtentSparkReporter(reportPath);

                sparkReporter.config().setDocumentTitle(
                        "Mifos Automation Report"
                );

                sparkReporter.config().setReportName(
                        "Mifos X Test Execution Report"
                );

                // Initialize ExtentReports
                extent = new ExtentReports();

                extent.attachReporter(sparkReporter);

                // System Information
                extent.setSystemInfo("Project", "Mifos X");
                extent.setSystemInfo("Tester", "Ajit Kumar");
                extent.setSystemInfo("Environment", "Local");
                extent.setSystemInfo("Browser", "Chrome");
                extent.setSystemInfo("OS", "Windows 11");

            } catch (IOException e) {

                throw new RuntimeException(
                        "Failed to initialize Extent Report", e
                );
            }
        }

        return extent;
    }
}
