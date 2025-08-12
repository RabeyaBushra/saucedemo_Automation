package TestRunner;

import Config.UserModel;
import Config.setup;
import Pages.allitemPage;
import Pages.loginPage;
import Utils.utils;
import org.json.simple.parser.ParseException;
import org.testng.annotations.Test;
import java.io.IOException;
import java.util.Map;

public class allitemTestRunner extends setup {

    public void login() throws IOException, ParseException, InterruptedException {
        loginPage loginPage=new loginPage(driver);
        Map<String, String> cred = utils.ReadArrayJsonData();
        String username=cred.get("username");
        String password= cred.get("password");
        UserModel userModel=new UserModel();
        userModel.setUsername(username);
        userModel.setPassword(password);

        loginPage.login(userModel);


    }

    @Test(priority = 1)
    public void itemselect() throws IOException, ParseException, InterruptedException {
        login();
        allitemPage allitemPage=new allitemPage(driver);
        allitemPage.itemclick();

    }

}
