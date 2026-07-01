package Tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.xml.XmlTest;


class TestBase {
    private static volatile TestBase instance;
    private static ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    ///* create a test base class for selenium automation framework this class consist of
    //  1)
    //  2) select execution environment

    ///  3)///*///
    ///
    ///  implemented singleton design pattern for browser initialization
    TestBase() {
    }

    /// private  static String browser;

    public void initDriver(String browser) {

        switch (browser) {

            case "chrome":
                driverThreadLocal.set(new ChromeDriver());
                break;
            case "firefox":
                driverThreadLocal.set(new FirefoxDriver());
                break;
            case "edge":
                driverThreadLocal.set(new EdgeDriver());
                break;
            default:
                throw new IllegalArgumentException("Unsupported browser" + browser);
        }
    }

    public static TestBase getInstance(String browser) {

        if (instance == null) {
            synchronized (TestBase.class) {
                instance = new TestBase();
            }

        }

        if (driverThreadLocal.get() == null) {
            instance.initDriver(browser);
        }

        return instance;
    }

    public WebDriver getDriver() {
        return driverThreadLocal.get();
    }

    public static void endBrowser() {
        if (driverThreadLocal.get() != null) {
            driverThreadLocal.get().quit();
        }
    }

    ///  implement run time parameter from maven to use browser
    @BeforeClass
    @Parameters("browser")
    public void setUp(String xmlBrowser) {
        //System.out.println("Selected browser from maven"+browser);
        // String browser= System.getParameter("browser");
        String browser = System.getProperty("browser", xmlBrowser);
        System.out.println(browser + "browser");
        WebDriver driver = null;
        driver = TestBase.getInstance(browser).getDriver();
        //  instance.initDriver(browser);

    }

    @AfterClass
    public void closeBrowser() {
        TestBase.endBrowser();
        System.out.println("Ended browser instance from Test base After Class ");
    }
}