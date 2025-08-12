package TestRunner;

import Pages.loginPage;
import Config.logindatasetfromcsv;
import Config.setup;
import org.json.simple.parser.ParseException;
import org.testng.annotations.Test;

import java.io.IOException;

public class loginTestRunnerCSV extends setup {



    @Test(priority = 1,description ="login with invalid cred", dataProvider = "LoginCSVData", dataProviderClass = logindatasetfromcsv.class)
    public void userLogin(String username, String password) throws IOException, ParseException {
        loginPage loginPage = new loginPage(driver);
        loginPage.login(username, password);
        System.out.println(" login with invalid");

    }


}
