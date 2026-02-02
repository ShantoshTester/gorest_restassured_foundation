package postapis;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;
import pojos.Credentials;

public class PostAPIs {

    @Test
    public void postCreateUserReqres() {
        // 1 define the baseURI
        RestAssured.baseURI = "https://reqres.in";
        // 2 make a request
        RequestSpecification request = RestAssured.given().log().all();
        request.contentType("application/json");
        request.header("x-api-key","reqres_308d9d1b7892482b9000d25ad3196535");
        // 3 construct the payload using string approach
        String payload = " {\n" +
                "    \"name\": \"shantoshkumar\",\n" +
                "    \"job\": \"automation-lead\"\n" +
                " }";
        // 4 pass the payload to the request
        request.body(payload);
        // 5 make a http request : post
        Response response = request.post("/api/users");
        // 6 verify the response status code
        int statuscode = response.getStatusCode();
        Assert.assertEquals(statuscode, 201,"Invalid Status Code");
        // 7 print the response body
        response.prettyPrint();
        // 8 validate status line
        Assert.assertTrue(response.getStatusLine().contains("201"),"Invalid Status Line");
    }

    @Test(enabled = false)
    public void postGenerateToken() {
        // 1 define the baseURI
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
        // 2 make a request
        RequestSpecification request = RestAssured.given().log().all();
        request.contentType("application/json");
        // 3 construct the payload using string approach
        String payload = "{\"username\": \"admin\",\"password\": \"password123\"}";
        // 4 pass the payload to the request
        request.body(payload);
        // 5 make a http request : post
        Response response = request.post("/auth");
        // 6 verify the response status code
        int statuscode = response.getStatusCode();
        Assert.assertEquals(statuscode, 200,"Invalid Status Code");
        // 7 print the response body
        response.prettyPrint();
        // 8 validate status line
        Assert.assertTrue(response.getStatusLine().contains("200"),"Invalid Status Line");
        // 9 retrieve the contents from the response body and validate
        JsonPath jsonpath = response.jsonPath();
        Object tokenValue = jsonpath.get("token");
        System.out.println("tokenValue: " + tokenValue);
        Assert.assertNotNull(tokenValue);
    }

    @Test(enabled = true)
    public void postGenerateTokenPOJO() throws JsonProcessingException {
        // 1 define the baseURI
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
        // 2 make a request
        RequestSpecification request = RestAssured.given().log().all();
        request.contentType("application/json");
        // 3 construct the payload using string approach
       Credentials credentials =new Credentials("admin","password123");
       ObjectMapper objectMapper = new ObjectMapper();
       String payload =  objectMapper.writeValueAsString(credentials);
        // 4 pass the payload to the request
        request.body(payload);
        // 5 make a http request : post
        Response response = request.post("/auth");
        // 6 verify the response status code
        int statuscode = response.getStatusCode();
        Assert.assertEquals(statuscode, 200,"Invalid Status Code");
        // 7 print the response body
        response.prettyPrint();
        // 8 validate status line
        Assert.assertTrue(response.getStatusLine().contains("200"),"Invalid Status Line");
        // 9 retrieve the contents from the response body and validate
        JsonPath jsonpath = response.jsonPath();
        Object tokenValue = jsonpath.get("token");
        System.out.println("tokenValue: " + tokenValue);
        Assert.assertNotNull(tokenValue);
    }


}
