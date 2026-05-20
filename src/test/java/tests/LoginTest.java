package tests;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductPage;
import utils.BaseTest;
import utils.ReportManager;
import utils.ScreenshotUtil;

public class LoginTest extends BaseTest {

    @Test
    public void loginTest() throws Exception {

        ExtentReports extent =
                ReportManager.getReport();

        ExtentTest test =
                extent.createTest("E-Commerce Test");

        setup();

        // LOGIN
        LoginPage lp = new LoginPage(driver);

        lp.login("standard_user", "secret_sauce");

        test.pass("Login Successful");

        Thread.sleep(2000);

        // PRODUCT
        ProductPage pp = new ProductPage(driver);

        pp.addProductToCart();

        test.pass("Product Added To Cart");

        Thread.sleep(2000);

        pp.openCart();

        test.pass("Cart Opened");

        Thread.sleep(2000);

        // CHECKOUT
        CheckoutPage cp = new CheckoutPage(driver);

        cp.clickCheckout();

        test.pass("Checkout Clicked");

        Thread.sleep(2000);

        cp.enterDetails();

        test.pass("Customer Details Entered");

        Thread.sleep(2000);

        cp.clickContinue();

        test.pass("Continue Clicked");

        Thread.sleep(2000);

        cp.finishOrder();

        test.pass("Order Finished Successfully");

        // SCREENSHOT
        ScreenshotUtil.captureScreenshot("OrderSuccess");

        test.pass("Screenshot Captured");

        Thread.sleep(3000);

        closeBrowser();

        extent.flush();
    }
}