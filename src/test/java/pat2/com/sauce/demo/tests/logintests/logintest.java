package pat2.com.sauce.demo.tests.logintests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pat2.com.sauce.demo.base.basetests;

public class logintest extends basetests
{
    @Test
    public void testerrormessage() throws InterruptedException {
        Loginpage.setusername("standard_user");
        Loginpage.setPassword("wrongpassword");
        Loginpage.clicklogin();
        Thread.sleep(5000);
       String Actualmessage = Loginpage.geterrormsg();
       Assert.assertTrue(Actualmessage.contains("Epic sadface: Username"));
    }

}
