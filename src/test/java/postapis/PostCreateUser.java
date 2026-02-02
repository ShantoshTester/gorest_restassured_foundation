package postapis;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.javafaker.Faker;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;
import pojos.User;

public class PostCreateUser {

    @Test(enabled = false)
    public void postCreateUserAPI() {
        RestAssured.baseURI = "https://gorest.co.in";
        RequestSpecification request = RestAssured.given().log().all();
        request.header("Content-Type", "application/json");
        request.header("Authorization", "Bearer f82c0c5e2bd087bf131294f88d372bc6fd40ea3ccd65d49d59c2af85c7e82b47");

        String payload = "{\"name\": \"Rajesh\",\"email\": \"rajesh1@gmail.com\",\"gender\": \"male\",\"status\": \"inactive\"}";
        request.body(payload);

        Response response = request.post("/public/v2/users");

        JsonPath jsonpath = response.jsonPath();
        Object id = jsonpath.get("id");
        System.out.println("ID generated for the User : " + id);
        Assert.assertNotNull(id);

        int statuscode = response.getStatusCode();
        Assert.assertEquals(statuscode, 201,"Invalid Status Code");

        response.prettyPrint();
        Assert.assertTrue(response.getStatusLine().contains("201"),"Invalid Status Line");

    }

    @Test(enabled = false)
    public void postCreateUserPojo() throws JsonProcessingException {
        RestAssured.baseURI = "https://gorest.co.in";
        RequestSpecification request = RestAssured.given().log().all();
        request.header("Content-Type", "application/json");
        request.header("Authorization", "Bearer f82c0c5e2bd087bf131294f88d372bc6fd40ea3ccd65d49d59c2af85c7e82b47");

        User user = new User("Shwetha","shwetha@test.com","female","inactive");
        ObjectMapper objectMapper = new ObjectMapper();
        String payload =  objectMapper.writeValueAsString(user);
        request.body(payload);

        Response response = request.post("/public/v2/users");

        JsonPath jsonpath = response.jsonPath();
        Object id = jsonpath.get("id");
        System.out.println("ID generated for the User : " + id);
        Assert.assertNotNull(id);

        int statuscode = response.getStatusCode();
        Assert.assertEquals(statuscode, 201,"Invalid Status Code");

        response.prettyPrint();
        Assert.assertTrue(response.getStatusLine().contains("201"),"Invalid Status Line");

    }

    @Test
    public void postCreateUserFaker() throws JsonProcessingException {
        RestAssured.baseURI = "https://gorest.co.in";
        RequestSpecification request = RestAssured.given().log().all();
        request.header("Content-Type", "application/json");
        request.header("Authorization", "Bearer f82c0c5e2bd087bf131294f88d372bc6fd40ea3ccd65d49d59c2af85c7e82b47");

        Faker faker = new Faker();
        String name = faker.name().firstName();
        String email = faker.internet().emailAddress();
        String gender = faker.demographic().sex();

        User user = new User(name,email,gender,"inactive");
        ObjectMapper objectMapper = new ObjectMapper();
        String payload =  objectMapper.writeValueAsString(user);
        request.body(payload);

        Response response = request.post("/public/v2/users");

        JsonPath jsonpath = response.jsonPath();
        Object id = jsonpath.get("id");
        System.out.println("ID generated for the User : " + id);
        Assert.assertNotNull(id);

        int statuscode = response.getStatusCode();
        Assert.assertEquals(statuscode, 201,"Invalid Status Code");

        response.prettyPrint();
        Assert.assertTrue(response.getStatusLine().contains("201"),"Invalid Status Line");

    }
}
