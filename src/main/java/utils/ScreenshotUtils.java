package utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtils {

    public static String captureScreenshot(WebDriver driver,
                                           String testName) {

        String time =
                new SimpleDateFormat("yyyyMMddHHmmss")
                        .format(new Date());

        String path =
                "screenshots/" + testName + "_" + time + ".png";

        try {

            TakesScreenshot ts =
                    (TakesScreenshot) driver;

            File src = ts.getScreenshotAs(OutputType.FILE);

            File dest = new File(path);

            FileUtils.copyFile(src, dest);

        } catch (Exception e) {

            e.printStackTrace();
        }

        return path;
    }
}