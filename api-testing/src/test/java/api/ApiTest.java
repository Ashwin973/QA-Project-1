package api;

// ─────────────────────────────────────────────
// ApiTest.java
// Tests public REST API at https://reqres.in
// Covers: GET, POST, PUT, DELETE
// No login needed — perfect for beginners!
// ─────────────────────────────────────────────

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class ApiTest {

    // ── Base URL: all requests start with this ──
    private static final String BASE_URL = "https://reqres.in/api";

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = BASE_URL;
    }

    // ────────────────────────────────────────
    // TC_API_001: GET all users
    // Expected: Status 200, list has users
    // ────────────────────────────────────────
    @Test(description = "TC_API_001 - GET list of users returns 200")
    public void testGetAllUsers() {
        given()
            .queryParam("page", 1)        // send ?page=1 in URL
        .when()
            .get("/users")                // GET /users
        .then()
            .statusCode(200)              // must return HTTP 200
            .body("data", not(empty()))   // 'data' array must not be empty
            .body("page", equalTo(1));    // page number must be 1
    }

    // ────────────────────────────────────────
    // TC_API_002: GET single user
    // Expected: Status 200, correct user ID
    // ────────────────────────────────────────
    @Test(description = "TC_API_002 - GET single user by ID returns correct data")
    public void testGetSingleUser() {
        given()
        .when()
            .get("/users/2")              // GET user with ID=2
        .then()
            .statusCode(200)
            .body("data.id", equalTo(2))  // user id must be 2
            .body("data.email", notNullValue()); // email must exist
    }

    // ────────────────────────────────────────
    // TC_API_003: GET user that doesn't exist
    // Expected: Status 404
    // ────────────────────────────────────────
    @Test(description = "TC_API_003 - GET non-existent user returns 404")
    public void testGetUserNotFound() {
        given()
        .when()
            .get("/users/999")            // ID 999 doesn't exist
        .then()
            .statusCode(404);             // must return HTTP 404 Not Found
    }

    // ────────────────────────────────────────
    // TC_API_004: POST - Create a new user
    // Expected: Status 201, name matches
    // ────────────────────────────────────────
    @Test(description = "TC_API_004 - POST create user returns 201 with correct data")
    public void testCreateUser() {
        // JSON body to send
        String requestBody = "{ \"name\": \"John Doe\", \"job\": \"QA Engineer\" }";

        Response response =
            given()
                .header("Content-Type", "application/json") // tell server we're sending JSON
                .body(requestBody)
            .when()
                .post("/users")                             // POST to /users
            .then()
                .statusCode(201)                            // 201 = Created
                .body("name", equalTo("John Doe"))
                .body("job", equalTo("QA Engineer"))
                .body("id", notNullValue())                 // server should give us an ID
                .extract().response();

        // Print response for learning
        System.out.println("Created User Response: " + response.prettyPrint());
    }

    // ────────────────────────────────────────
    // TC_API_005: PUT - Update a user
    // Expected: Status 200, updated name returned
    // ────────────────────────────────────────
    @Test(description = "TC_API_005 - PUT update user returns 200 with new data")
    public void testUpdateUser() {
        String updateBody = "{ \"name\": \"Jane Smith\", \"job\": \"Senior QA\" }";

        given()
            .header("Content-Type", "application/json")
            .body(updateBody)
        .when()
            .put("/users/2")             // update user with ID=2
        .then()
            .statusCode(200)
            .body("name", equalTo("Jane Smith"))
            .body("updatedAt", notNullValue()); // server returns timestamp
    }

    // ────────────────────────────────────────
    // TC_API_006: DELETE a user
    // Expected: Status 204 (No Content)
    // ────────────────────────────────────────
    @Test(description = "TC_API_006 - DELETE user returns 204")
    public void testDeleteUser() {
        given()
        .when()
            .delete("/users/2")          // delete user ID=2
        .then()
            .statusCode(204);            // 204 = Deleted, no body returned
    }

    // ────────────────────────────────────────
    // TC_API_007: Response time check
    // Expected: Response in under 3 seconds
    // ────────────────────────────────────────
    @Test(description = "TC_API_007 - GET users response time under 3000ms")
    public void testResponseTime() {
        Response response =
            given()
            .when()
                .get("/users")
            .then()
                .statusCode(200)
                .extract().response();

        long responseTime = response.getTime();
        System.out.println("Response Time: " + responseTime + " ms");

        Assert.assertTrue(
            responseTime < 3000,
            "Response time should be under 3000ms, but was: " + responseTime + "ms"
        );
    }
}
