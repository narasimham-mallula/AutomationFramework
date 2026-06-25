package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

public class JsonUtils {
    private static JsonNode testData;
    static{
        try{
            ObjectMapper mapper = new ObjectMapper();
            testData = mapper.readTree(new File("src/test/resources/testdata/loginData.json"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String getTestData(String usertype, String field){
        return testData.get(usertype).get(field).asText();
    }

    public static <T> T readJsonObject(String filePath, Class<T> clazz){
        try{
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(new File(filePath),clazz);
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }
}
