package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class BaseTest {

    public static WebDriver driver;

    public void setup() {

        System.setProperty("webdriver.edge.driver",
                "C:\\Users\\Dell\\Desktop\\Drivers\\msedgedriver.exe");

        driver = new EdgeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");
    }

    public void closeBrowser() {

        driver.quit();
    }
}