import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

public class Rest_Assure {
    @Test
    public void getUserDetails() {

        given()
                .relaxedHTTPSValidation()  // 3shan SSLHandshakeException
                .baseUri("https://jsonplaceholder.typicode.com")
                .header("Content-Type", "application/json")
                .when()
                .get("/users/1")
                .then()
                .statusCode(200)                          // Validate status code is 200 OK
                .body("name", equalTo("Leanne Graham"))    // Validate response body field
                .body("email", containsString("@"));       // Validate email format
    }
}
