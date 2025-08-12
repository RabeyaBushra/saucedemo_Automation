package Pages;

import Config.UserModel;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class loginPage {

    @FindBy(id ="user-name")
    public WebElement username;

    @FindBy(id ="password")
    public WebElement password;

    @FindBy(id ="login-button")
    public WebElement loginbutton;


    @FindBy(id="react-burger-menu-btn")
    public WebElement menu_btn;

    @FindBy(className = "menu-item")
    public List<WebElement> Items;



    public loginPage(WebDriver driver)
    {
        PageFactory.initElements(driver,this);
    }

    public void login(UserModel userModel)
    {
        username.sendKeys(userModel.getUsername());
        password.sendKeys(userModel.getPassword());
        loginbutton.click();




    }
    public void logOut()
    {
        menu_btn.click();
        Items.get(2).click();
    }

    public void login(String Username, String Password) {
        username.sendKeys(Username);
        password.sendKeys(Password);
        loginbutton.click();
    }
}
