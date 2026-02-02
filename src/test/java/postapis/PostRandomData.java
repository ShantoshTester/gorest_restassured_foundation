package postapis;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.javafaker.Faker;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;
import pojos.UserReqres;


public class PostRandomData {

    @Test
    public void testPostRandomData() throws JsonProcessingException {

        // 1 define base uri
        RestAssured.baseURI = "https://reqres.in";
        // 2 make a request
        RequestSpecification request = RestAssured.given().log().all();
        // 3 add the header content type
        request.header("Content-Type", "application/json");
        request.header("x-api-key","reqres_308d9d1b7892482b9000d25ad3196535");
        // 4 create an object of faker library
        Faker faker = new Faker();
        String name = faker.name().fullName();
        String job = faker.job().position();

        // 5 pass the payload - passing the payload from a pojo class
        UserReqres user = new UserReqres(name,job);
        ObjectMapper objectMapper = new ObjectMapper();
        String payload =  objectMapper.writeValueAsString(user);

        // 6 attach the above payload to the request
        request.body(payload);
        // 7 call the http method or make a post call
        Response response = request.post("/api/users");
        System.out.println("============== RESPONSE SECTION =======================");

        // 9 printing the response body
        response.prettyPrint();

    }
}
