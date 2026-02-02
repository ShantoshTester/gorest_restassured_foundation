package postapis;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;
import pojos.Booking;
import pojos.Bookingdates;

import java.io.File;

public class CreateBooking {

    @Test(enabled = false)
    public void postCreateBooking() {
        // 1 define the baseURI
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
        // 2 make a request
        RequestSpecification request = RestAssured.given().log().all();
        request.contentType("application/json");
        // 3 construct the payload using file approach
        File payload = new File("./src/test/resources/jsondata/booking/bookingpayload.json");
        // 4 pass the payload to the request
        request.body(payload);
        // 5 make a http request : post
        Response response = request.post("/booking");
        // 6 verify the response status code
        int statuscode = response.getStatusCode();
        Assert.assertEquals(statuscode, 200,"Invalid Status Code");
        // 7 print the response body
        response.prettyPrint();
        // 8 validate status line
        Assert.assertTrue(response.getStatusLine().contains("200"),"Invalid Status Line");
        // 9 retrieve the contents from the response body and validate
        JsonPath jsonpath = response.jsonPath();
        Object bookingId = jsonpath.get("bookingid");
        System.out.println("Booking ID : " + bookingId);
        Assert.assertNotNull(bookingId);
    }

    @Test
    public void postCreateBookingPOJO() throws JsonProcessingException {
        // 1 define the baseURI
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
        // 2 make a request
        RequestSpecification request = RestAssured.given().log().all();
        request.contentType("application/json");
        // 3 construct the payload using pojo approach
        Bookingdates bookingdates = new Bookingdates("2025-12-24","2026-01-02");
        Booking booking = new Booking("Shantosh","Kumar",
                111,true,bookingdates,"Breakfast");
        // converting the normal class object to a object mapper string
        ObjectMapper objectMapper = new ObjectMapper();
        String payload =  objectMapper.writeValueAsString(booking);
        // 4 pass the payload to the request
        request.body(payload);
        // 5 make a http request : post
        Response response = request.post("/booking");
        // 6 verify the response status code
        int statuscode = response.getStatusCode();
        Assert.assertEquals(statuscode, 200,"Invalid Status Code");
        // 7 print the response body
        response.prettyPrint();
        // 8 validate status line
        Assert.assertTrue(response.getStatusLine().contains("200"),"Invalid Status Line");
        // 9 retrieve the contents from the response body and validate
        JsonPath jsonpath = response.jsonPath();
        Object bookingId = jsonpath.get("bookingid");
        System.out.println("Booking ID : " + bookingId);
        Assert.assertNotNull(bookingId);
    }
}
