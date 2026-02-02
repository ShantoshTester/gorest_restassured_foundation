package getapis;

import io.restassured.RestAssured;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class GetAPIs {

    @Test
    public void getAllInactiveFemaleUsers() {
        RestAssured.baseURI = "https://gorest.co.in";
        // use given when and then to write the steps
        given().log().all()
                .queryParam("status","inactive").queryParam("gender","female")
                .when().get("/public/v2/users")
                .then().log().all()
                .statusCode(200).header("x-content-type-options","nosniff");
    }

    @Test(enabled = true)
    public void getAllComments() {
        // define the baseURI
        RestAssured.baseURI = "https://gorest.co.in";
        // use given when and then to write the steps
        given().log().all()
                .when().get("/public/v2/comments")
                .then().log().all()
                .statusCode(200).header("x-content-type-options","nosniff");
    }

    @Test(enabled = true)
    public void getAllTodos() {
        // define the baseURI
        RestAssured.baseURI = "https://gorest.co.in";
        // use given when and then to write the steps
        given().log().all()
                .when().get("/public/v2/todos")
                .then().log().all()
                .statusCode(200).header("x-content-type-options","nosniff");
    }

    @Test(enabled = true)
    public void getAllPosts() {
        // define the baseURI
        RestAssured.baseURI = "https://gorest.co.in";
        // use given when and then to write the steps
        given().log().all()
                .when().get("/public/v2/posts")
                .then().log().all()
                .statusCode(200).header("x-content-type-options","nosniff");
    }

    @Test(enabled = true)
    public void getAllUsers() {
        // 1 define base URI
        RestAssured.baseURI = "https://gorest.co.in";
        // 2 write the steps using bdd keywords using given(condition) when(action) then(result)
        given().log().all().contentType("application/json")
                .when().get("/public-api/users")
                .then().log().all()
                .statusCode(200)
                .header("Transfer-Encoding","chunked")
                .header("Server","cloudflare");
    }

    @Test(enabled = true)
    public void getSingleUser() {
        // 1 define base URI
        RestAssured.baseURI = "https://gorest.co.in";
        // 2 write the steps using bdd keywords using given(condition) when(action) then(result)
        given().log().all().contentType("application/json")
                .pathParam("id","8228890")
                .when().get("/public/v2/users/{id}")
                .then().log().all()
                .statusCode(200)
                .header("Transfer-Encoding","chunked")
                .header("Server","cloudflare");
    }


}
