package pat2.com.sauce.demo.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import sauce.dem.oages.basepage;
import sauce.dem.oages.loginpage;
import sauce.dem.oages.productspage;

public class basetests
{
    protected WebDriver driver;
    protected basepage Basepage;
    protected loginpage Loginpage;
    protected productspage Produuctpage;
    private String URL ="https://www.saucedemo.com/";
    @BeforeClass
    public void setup()
    {
        driver = new ChromeDriver();
        Basepage = new basepage();
        Loginpage = new loginpage();
        Produuctpage = new productspage();
        Basepage.setDriver(driver);
        driver.get(URL);
    }
    @AfterClass
    public void teardown()
    {
       driver.quit();

    }

}
