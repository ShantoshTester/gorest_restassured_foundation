package postapis;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.annotations.Test;

import java.lang.reflect.Field;
import java.util.LinkedHashMap;

import static io.restassured.RestAssured.given;

public class CreateUserUsingObjectMapper {

    @Test
    public void testCreateUserObjectMapper() throws Exception {

        // create an object of jsonobject class
        JSONObject jsonObject = new JSONObject();

        // to pass the payload in the sequence what we want we need to add these following 3 lines of code
        Field map = jsonObject.getClass().getDeclaredField("map");
        map.setAccessible(true);
        map.set(jsonObject, new LinkedHashMap<>());
        map.setAccessible(false);

        // put() is the method to insert objects into JSONObject
        jsonObject.put("name","dhaval");
        jsonObject.put("job-title","qa-manager");

        // create an object of jsonarray and add the elements
        JSONArray skill = new JSONArray();
        skill.put("Java");
        skill.put("Selenium");
        skill.put("RestAssured");
        skill.put("Postman");

        jsonObject.put("skills",skill);

        JSONObject detail = new JSONObject();
        detail.put("company","capgemini");
        detail.put("email","dhavaltest@gmail.com");

        jsonObject.put("details",detail);

        // making a post call using bdd approach
        Response response = given().log().all()
                .contentType(ContentType.JSON)
                .header("x-api-key","reqres_308d9d1b7892482b9000d25ad3196535")
                .when().body(jsonObject.toString()).log().all().post("https://reqres.in/api/users");

        System.out.println("************************ Response Output ****************************");
        response.prettyPrint();

    }
}
