package sauce.dem.oages;

import org.openqa.selenium.By;

public class loginpage extends basepage
{
    private By username = By.id("user-name");
    private By password = By.id("password");
    private By loginbutton = By.id("login-button");
    private By errormessage = By.cssSelector("#login_button_container h3");

    public void setusername(String text)
    {
        set(username, text);
    }
    public void setPassword(String text)
    {
        set(password, text);
    }
    public productspage clicklogin()
    {
        click(loginbutton);
        return new productspage();
    }
    public productspage logintoapplication(String username, String password)
    {
        setusername(username);
        setPassword(password);
        clicklogin();
        return new productspage();
    }
    public String geterrormsg()
    {
        return find(errormessage).getText();
    }
}
