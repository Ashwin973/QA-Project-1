package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class ApiTest {

    private static final String BASE_URL = "https://jsonplaceholder.typicode.com";

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = BASE_URL;
        RestAssured.useRelaxedHTTPSValidation();
        RestAssured.requestSpecification = given().header("User-Agent", "Mozilla/5.0");
    }

    @Test(description = "TC_API_001 - GET list of posts returns 200")
    public void testGetAllPosts() {
        given()
        .when()
            .get("/posts")
        .then()
            .statusCode(200)
            .body("", not(empty()));
    }

    @Test(description = "TC_API_002 - GET single post by ID returns 200")
    public void testGetSinglePost() {
        given()
        .when()
            .get("/posts/1")
        .then()
            .statusCode(200)
            .body("id", equalTo(1));
    }

    @Test(description = "TC_API_003 - GET non-existent post returns 404")
    public void testGetPostNotFound() {
        given()
        .when()
            .get("/posts/999")
        .then()
            .statusCode(404);
    }

    @Test(description = "TC_API_004 - POST create post returns 201")
    public void testCreatePost() {
        String requestBody = "{ \"title\": \"foo\", \"body\": \"bar\", \"userId\": 1 }";
        given()
            .header("Content-Type", "application/json")
            .body(requestBody)
        .when()
            .post("/posts")
        .then()
            .statusCode(201)
            .body("title", equalTo("foo"));
    }

    @Test(description = "TC_API_005 - Response time under 3000ms")
    public void testResponseTime() {
        Response response = given().when().get("/posts").then().statusCode(200).extract().response();
        Assert.assertTrue(response.getTime() < 3000);
    }
}
