package testNg;
import org.testng.annotations.*;

public class BaseTest {

    @BeforeSuite
    public void beforeSuite() {
        System.out.println("Before Suite");
    }
    @Test
    public void setUp(){
        System.out.println("browser is launched");
    }

    @BeforeMethod
    public void beforeMethod() {
        System.out.println("Before Method");
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("After Method");
    }

    @AfterSuite
    public void afterSuite() {
        System.out.println("After Suite");
    }
}