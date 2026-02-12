package utils;

import java.util.HashMap;
import java.util.Map;


public class Excel{

    
    public static Map<String, String> getTestData(String sheetName, int rowNum) {

        // Dummy data for demonstration purpose
        Map<String, String> testData = new HashMap<>();

        testData.put("username", "testuser");
        testData.put("password", "testpass");
        testData.put("firstName", "John");
        testData.put("lastName", "Doe");

        return testData;
    }
}
