package schemavalidator;

import io.restassured.RestAssured;
import org.testng.annotations.Test;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class JsonSchemaValidator {

    @Test
    public void testValidateGetUsersSchema() {
        System.out.println("========== SCHEMA VALIDATED STARTED ==========");
        RestAssured.given().log().all()
                .contentType("application/json")
                .header("Authorization","Bearer f82c0c5e2bd087bf131294f88d372bc6fd40ea3ccd65d49d59c2af85c7e82b47")
                .when().log().all().get("https://gorest.co.in/public/v2/users")
                .then().log().all()
                .assertThat()
                .body(matchesJsonSchemaInClasspath("getUsersSchema.json"));
        System.out.println("========== SCHEMA VALIDATED SUCCESSFULLY ==========");
    }
}
