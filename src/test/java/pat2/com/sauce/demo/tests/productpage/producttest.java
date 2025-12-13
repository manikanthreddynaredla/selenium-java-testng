package pat2.com.sauce.demo.tests.productpage;

import org.testng.Assert;
import org.testng.annotations.Test;
import pat2.com.sauce.demo.base.basetests;

public class producttest extends basetests
{
    @Test
    public void checkproductpagesisdisplayed()
    {
        Loginpage.logintoapplication("standard_user","secret_sauce");
        Boolean actualresult = Produuctpage.producthederdisplayed();
        Assert.assertTrue(actualresult);

    }
}
