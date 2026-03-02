package testNg;

import com.aventstack.extentreports.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import utilities.ExtentManager;

public class LoginTest {

    WebDriver driver;
    ExtentReports extent;
    ExtentTest test;

    @BeforeSuite
    public void setupReport() {
        extent = ExtentManager.getInstance();
    }

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
    }

    @Test
    public void googleTitleTest() {

        test = extent.createTest("Google Title Test");

        driver.get("https://www.google.com");

        String title = driver.getTitle();

        if(title.equals("Google")) {
            test.pass("Title matched successfully");
        } else {
            test.fail("Title did not match");
        }

        Assert.assertEquals(title, "Google");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

    @AfterSuite
    public void flushReport() {
        extent.flush();   // VERY IMPORTANT
    }
}