package getapis;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.List;

public class GetAPIsNonBDD {

    @Test
    public void getAllUsersAPI() {
        // 1 define the baseURI
        RestAssured.baseURI = "https://gorest.co.in";
        // Constructing the request
        System.out.println("================== REQUEST SECTION ===================================");
        RequestSpecification request = RestAssured.given().log().all();
        request.header("Authorization","Bearer f82c0c5e2bd087bf131294f88d372bc6fd40ea3ccd65d49d59c2af85c7e82b47");
        request.header("Content-Type","application/json");
        Response response = request.get("/public/v2/users");
        System.out.println("================== RESPONSE SECTION ===================================");
        System.out.println(response.body().asString());
        response.prettyPrint();
        int statusCode = response.statusCode();
        System.out.println("++++++++++++++++++ RESPONSE VALIDATION +++++++++++++++++++++++");

        System.out.println("status-code : "+statusCode);
        Assert.assertEquals(200, statusCode);

        String statusLine = response.getStatusLine();
        System.out.println(statusLine);
        Assert.assertTrue(statusLine.contains("200"));

        String actual = "SAMEORIGIN";
        String expected = response.getHeader("x-frame-options");
        System.out.println(expected);
        Assert.assertEquals(actual, expected,"headers value not matched");
    }

    @Test
    public void getSingleUserAPI() {
        // 1 define the baseURI
        RestAssured.baseURI = "https://gorest.co.in";
        // Constructing the request
        System.out.println("================== REQUEST SECTION ===================================");
        RequestSpecification request = RestAssured.given().log().all();
        request.header("Authorization","Bearer f82c0c5e2bd087bf131294f88d372bc6fd40ea3ccd65d49d59c2af85c7e82b47");
        request.header("Content-Type","application/json");
        request.pathParam("id","8228890");
        Response response = request.get("/public/v2/users/{id}");
        System.out.println("================== RESPONSE SECTION ===================================");
        System.out.println(response.body().asString());
        response.prettyPrint();
        int statusCode = response.statusCode();
        System.out.println("++++++++++++++++++ RESPONSE VALIDATION +++++++++++++++++++++++");

        System.out.println("status-code : "+statusCode);
        Assert.assertEquals(200, statusCode);

        String statusLine = response.getStatusLine();
        System.out.println(statusLine);
        Assert.assertTrue(statusLine.contains("200"));

        String actual = "SAMEORIGIN";
        String expected = response.getHeader("x-frame-options");
        System.out.println(expected);
        Assert.assertEquals(actual, expected,"headers value not matched");
    }

    @Test
    public void getActiveMaleAPI() {
        // 1 define the baseURI
        RestAssured.baseURI = "https://gorest.co.in";
        // Constructing the request
        System.out.println("================== REQUEST SECTION ===================================");
        RequestSpecification request = RestAssured.given().log().all();
        request.header("Authorization","Bearer f82c0c5e2bd087bf131294f88d372bc6fd40ea3ccd65d49d59c2af85c7e82b47");
        request.header("Content-Type","application/json");
        request.queryParam("status","active");
        request.queryParam("gender","male");
        Response response = request.get("/public/v2/users/");
        System.out.println("================== RESPONSE SECTION ===================================");
        System.out.println(response.body().asString());
        response.prettyPrint();
        int statusCode = response.statusCode();
        System.out.println("++++++++++++++++++ RESPONSE VALIDATION +++++++++++++++++++++++");

        System.out.println("status-code : "+statusCode);
        Assert.assertEquals(200, statusCode);

        String statusLine = response.getStatusLine();
        System.out.println(statusLine);
        Assert.assertTrue(statusLine.contains("200"));

        String actual = "SAMEORIGIN";
        String expected = response.getHeader("x-frame-options");
        System.out.println(expected);
        Assert.assertEquals(actual, expected,"headers value not matched");

        // ================== CUSTOM VALIDATION FOR GENDER ==================
        List<String> genderList = response.jsonPath().getList("gender");
        System.out.println("----- Validating all genders are male -----");

        for (String gender : genderList) {
            System.out.println("Gender found: " + gender);
            Assert.assertEquals(gender, "male", "Gender mismatch found!");
        }
        System.out.println("All genders are male ✔");
    }






}
