package utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtil {

    // Screenshot ko screenshots/ folder me PNG file ki tarah save karta hai
    public static String saveToFile(WebDriver driver, String testName) {
        try {
            Path folder = Paths.get("screenshots");
            Files.createDirectories(folder);

            String time = new SimpleDateFormat("yyyyMMdd_HHmmss_SSS").format(new Date());
            Path target = folder.resolve(testName + "_" + time + ".png");

            Path source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE).toPath();
            Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);
            return target.toString();
        } catch (IOException e) {
            System.out.println("Screenshot save nahi hua: " + e.getMessage());
            return null;
        }
    }

    // HTML report ke andar dikhane ke liye Base64 text
    public static String asBase64(WebDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
    }
}
