
package utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriverException;

import driver.DriverManager;

public class ScreenshotUtil {

    public static String captureScreenshot(String testName) {

        String timestamp = String.valueOf(System.currentTimeMillis());

        String fileName = testName + "_" + timestamp + ".png";

        Path destination = Paths.get(System.getProperty("user.dir"),"test-output","screenshots",fileName);
        

        try {

            // Create screenshot directory
            Files.createDirectories(destination.getParent());

            // Capture screenshot
            File source = ((TakesScreenshot)DriverManager.getDriver()).getScreenshotAs(OutputType.FILE);

            // Save screenshot
            Files.copy(source.toPath(), destination);

            System.out.println("Screenshot saved: " + destination);

            return destination.toString();

        } catch (IOException | WebDriverException e) {

            System.err.println("Failed to capture screenshot: " + e.getMessage());

            return null;
        }
    }
}
