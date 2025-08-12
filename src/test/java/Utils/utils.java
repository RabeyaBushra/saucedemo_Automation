package Utils;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class utils {

    public static void saveCredentials(String username, String password) throws IOException, ParseException {
        JSONParser jsonParser=new JSONParser();
        JSONArray jsonArray= (JSONArray) jsonParser.parse(new FileReader("./src/test/resources/user.json"));
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("username", username);
        jsonObject.put("password", password);
        jsonArray.add(jsonObject);
        // Write to file
        try (FileWriter file = new FileWriter("./src/test/resources/Exam.json")) {
            file.write(jsonArray.toJSONString());
            file.flush();
            System.out.println("Credentials saved to user.json");
        } catch (IOException e) {
            System.err.println("Failed to write to user.json: " + e.getMessage());
        }
    }

    public static Map<String, String> ReadArrayJsonData() throws IOException, ParseException {
        JSONParser jsonParser = new JSONParser();
        JSONArray jsonArray = (JSONArray) jsonParser.parse(new FileReader(".\\src\\test\\resources\\user.json"));
        JSONObject jsonObject = (JSONObject) jsonArray.get(0);
        String username = jsonObject.get("username").toString();
        String password = jsonObject.get("password").toString();

        Map<String, String> credentials = new HashMap<>();
        credentials.put("username", username);
        credentials.put("password", password);

        return credentials;
    }

}
