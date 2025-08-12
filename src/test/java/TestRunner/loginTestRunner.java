package TestRunner;

import Pages.loginPage;
import Config.setup;
import Utils.utils;
import org.json.simple.parser.ParseException;
import org.testng.annotations.Test;

import java.io.IOException;




public class loginTestRunner extends setup {

@Test(priority =1 ,description = "login Test" , groups = "smoke",enabled = false)

public void doLoginInvalidcred() throws InterruptedException, IOException, ParseException {
    loginPage loginPage=new loginPage(driver);
    if(System.getProperty("username")!=null && System.getProperty("password")!=null )
    {
        String user = System.getProperty("username");
        String pass = System.getProperty("password");
        loginPage.login(user,pass);
        Thread.sleep(7000);


    }
    else
    {
        String user = "standard_user";
        String pass = "secret_sau";
        loginPage.login(user,pass);
        driver.navigate().refresh();

    }


}


    @Test(priority =2 ,description = "login Test",groups = "smoke")

    public void doLogin() throws InterruptedException, IOException, ParseException {
        loginPage loginPage=new loginPage(driver);
        if(System.getProperty("username")!=null && System.getProperty("password")!=null )
        {
            String user = System.getProperty("username");
            String pass = System.getProperty("password");
            loginPage.login(user,pass);
            Thread.sleep(7000);
            utils.saveCredentials(user,pass);
            //loginPage.logOut();


        }
        else
        {
            String user = "standard_user";
            String pass = "secret_sauce";
            System.out.println(" Manual login ");
            loginPage.login(user,pass);
            utils.saveCredentials(user,pass);
            //loginPage.logOut();
        }


    }


}
