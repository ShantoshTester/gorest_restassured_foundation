package updateapis;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

import java.io.File;

public class UpdateAPIs {

    Object id;

    @Test(priority = 1)
    public void testPostCreateUser() {
        System.out.println("************************ STARTING POST REQUEST ***************************");
        RestAssured.baseURI = "https://gorest.co.in";
        RequestSpecification request = RestAssured.given().log().all();
        request.contentType("application/json");
        request.header("Authorization",
                "Bearer f82c0c5e2bd087bf131294f88d372bc6fd40ea3ccd65d49d59c2af85c7e82b47");
        File payload = new File("./src/test/resources/jsondata/booking/post.json");
        request.body(payload);
        Response response = request.post("/public/v2/users");
        System.out.println("************************ Response Output ***************************");
        response.prettyPrint();
        JsonPath jsonPath = response.jsonPath();
        id = jsonPath.get("id");
        System.out.println("id: " + id);
        System.out.println("************************ ENDING POST REQUEST ***************************");
        System.out.println();
    }

    @Test(priority = 2)
    public void testPutUser() {
        System.out.println("************************ STARTING PUT REQUEST ***************************");
        RestAssured.baseURI = "https://gorest.co.in";
        RequestSpecification request = RestAssured.given().log().all();
        request.contentType("application/json");
        request.header("Authorization",
                "Bearer f82c0c5e2bd087bf131294f88d372bc6fd40ea3ccd65d49d59c2af85c7e82b47");
        File payload = new File("./src/test/resources/jsondata/booking/put.json");
        request.body(payload);
        Response response = request.put("/public/v2/users/"+id);
        System.out.println("************************ Response Output ***************************");
        response.prettyPrint();
        JsonPath jsonPath = response.jsonPath();
        Object status = jsonPath.get("status");
        System.out.println("updated status : " + status);
        System.out.println("************************ ENDING PUT REQUEST ***************************");
        System.out.println();
    }

    @Test(priority = 3)
    public void testPatchUser() {
        System.out.println("************************ STARTING PATCH REQUEST ***************************");
        RestAssured.baseURI = "https://gorest.co.in";
        RequestSpecification request = RestAssured.given().log().all();
        request.contentType("application/json");
        request.header("Authorization",
                "Bearer f82c0c5e2bd087bf131294f88d372bc6fd40ea3ccd65d49d59c2af85c7e82b47");
        File payload = new File("./src/test/resources/jsondata/booking/patch.json");
        request.body(payload);
        Response response = request.patch("/public/v2/users/"+id);
        System.out.println("************************ Response Output ***************************");
        response.prettyPrint();
        JsonPath jsonPath = response.jsonPath();
        Object status = jsonPath.get("status");
        System.out.println("updated status : " + status);
        System.out.println("************************ ENDING PATCH REQUEST ***************************");
        System.out.println();
    }
}
