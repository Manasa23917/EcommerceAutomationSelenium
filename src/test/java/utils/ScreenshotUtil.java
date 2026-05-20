package utils;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class ScreenshotUtil extends BaseTest {

    public static void captureScreenshot(String fileName)
            throws Exception {

        File src =
                ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

        File dest =
                new File("screenshots/" + fileName + ".png");

        FileUtils.copyFile(src, dest);

        System.out.println("Screenshot Saved");
    }
}