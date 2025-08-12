package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class allitemPage {

    @FindBy(id="react-burger-menu-btn")
    public WebElement menu_btn;

    @FindBy(className = "menu-item")
    public List<WebElement> Items;


    @FindBy(className = "product_sort_container")
    public WebElement dropdown;

    public allitemPage(WebDriver driver)
    {
        PageFactory.initElements(driver,this);

    }

    public void itemclick()
    {
        menu_btn.click();
        Items.get(0).click();
        Select select=new Select(dropdown);
        select.selectByValue("za");
    }
}
