package postapis;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import static io.restassured.RestAssured.given;

public class CreateUserUsingMap {

    @Test
    public void createUserUsingMap() {
        // 1 Construct the payload using Map Concept
        HashMap<String, Object> map = new LinkedHashMap<String, Object>();
        map.put("name","ashwini");
        map.put("job-title","automation-engineer");

        ArrayList<String> sk = new ArrayList<String>();
        sk.add("Java");
        sk.add("Selenium");
        sk.add("RestAssured");
        sk.add("GithubCopilot");

        map.put("skills",sk);

        HashMap<String, Object> detail = new LinkedHashMap<String, Object>();
        detail.put("company","capgemini");
        detail.put("email","ashwini@gmail.com");

        map.put("details",detail);

        // making a post call using bdd approach
       Response response = given().log().all()
               .contentType(ContentType.JSON)
               .header("x-api-key","reqres_308d9d1b7892482b9000d25ad3196535")
                .when().body(map).log().all().post("https://reqres.in/api/users");

        System.out.println("************************ Response Output ****************************");
        response.prettyPrint();

    }
}
