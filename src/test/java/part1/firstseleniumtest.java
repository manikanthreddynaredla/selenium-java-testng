package part1;

import com.google.errorprone.annotations.Var;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class firstseleniumtest
{
    WebDriver driver;
    @BeforeClass
    public void setup()
    {
        driver = new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

    }
    @Test
    public void login() throws InterruptedException {
        Thread.sleep(2000);
        WebElement username = driver.findElement(By.name("username"));
        username.sendKeys("Admin");
        var password = driver.findElement(By.name("password"));
        password.sendKeys("admin123");
        driver.findElement(By.tagName("button")).click();
        Thread.sleep(2000);
        String ActualDashboardname= driver.findElement(By.tagName("h6")).getText();
        System.out.println(ActualDashboardname);
        String Expecteddashboardname = "Dashboard";
        Assert.assertEquals(ActualDashboardname,Expecteddashboardname);

    }
    @AfterClass
    public void teardown()
    {
       driver.quit();
    }

}
