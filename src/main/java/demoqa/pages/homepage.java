package demoqa.pages;

import org.openqa.selenium.By;
import sauce.dem.oages.basepage;

public class homepage extends basepage
{
    private By forms = By.xpath("//div[@id='app']//h5");

    public Formspage clickformpage()
    {
        click(forms);
        return new Formspage();
    }
}
