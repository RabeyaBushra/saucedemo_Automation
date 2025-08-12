package Config;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.testng.annotations.DataProvider;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class logindatasetfromcsv {

    @DataProvider(name = "LoginCSVData")

    public Object[][] getCSVData() throws IOException {

        List<Object[]> data=new ArrayList<>();
        CSVParser csvParser= new CSVParser(new FileReader("./src/test/resources/users.csv"), CSVFormat.DEFAULT.withFirstRecordAsHeader());

        for(CSVRecord csvRecord: csvParser){
            String username=csvRecord.get("username");
            String password=csvRecord.get("password");
            //Object array create
            Object[] pair = new Object[]{username, password};
            data.add(pair);//multiple Object array insert into list
        }
        return data.toArray(new Object[0][]);//list array (2D format Object[][]) te convert kore return kore.
        //[["user1", "pass1"],["user2", "pass2"]]
    }


    }


