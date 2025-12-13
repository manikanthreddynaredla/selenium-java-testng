package sauce.dem.oages;

import org.openqa.selenium.By;

public class productspage extends basepage
{
    private By productsheader = By.xpath("//span[text()='Products']");

    public boolean producthederdisplayed()
    {
        return find(productsheader).isDisplayed();
    }
}
