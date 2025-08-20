import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class GoRestAPITest {


    private static final String TOKEN = "YOUR_ACCESS_TOKEN";
    private static final String BASE_URL = "https://gorest.co.in/public/v2/users";


    @Test
    public void testCreateUserAndVerifyIdIsNumeric() {

        String email = "user" + System.currentTimeMillis() + "@example.com";

        // Create user (Scenario 1)
        Response response = given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + TOKEN)
                .body("{ \"name\": \"Akshay Tester\", " +
                        "\"gender\": \"male\", " +
                        "\"email\": \"" + email + "\", " +
                        "\"status\": \"active\" }")
                .when()
                .post()
                .then()
                .statusCode(201)
                .body("id", notNullValue())
                .extract()
                .response();

        int id = response.jsonPath().getInt("id");
        assert id > 0 : "ID should be a positive number";
        System.out.println("✅ Created User with ID: " + id);
    }

    @Test
    public void testVerifyFirstUserStatus() {
        // Scenario 2: Verify status of first entry
        given()
                .baseUri(BASE_URL)
                .when()
                .get()
                .then()
                .statusCode(200)
                .body("[0].status", anyOf(equalTo("active"), equalTo("inactive")));

        System.out.println("✅ First user status is either active or inactive");
    }
}
