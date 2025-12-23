package part3.qapage.basepage.base;

import demoqa.pages.homepage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import sauce.dem.oages.basepage;

public class basetests
{
    protected basepage Basepage;
    protected homepage Homepage;
    protected WebDriver driver ;
    private String URL ="https://demoqa.com/";
    @BeforeClass
    public void setup()
    {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }
    @BeforeMethod
    public void applicationstat()
    {
        Basepage = new basepage();
        Homepage = new homepage();
        Basepage.setDriver(driver);
        driver.get(URL);

    }
    @AfterClass
    public void teardown()
    {
        driver.quit();
    }

}
