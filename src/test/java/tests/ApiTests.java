package tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ApiTests {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    public void getUsers_returns200() {
        Response response = RestAssured.given()
                .when()
                .get("/users");

        response.then().statusCode(200);
    }

    @Test
    public void getSinglePost_returnsCorrectSchema() {
        Response response = RestAssured.given()
                .when()
                .get("/posts/1");

        response.then()
                .statusCode(200)
                .body("id", org.hamcrest.Matchers.equalTo(1));
    }

    @Test
    public void createPost_returns201() {
        String requestBody = "{ \"title\": \"test\", \"body\": \"test body\", \"userId\": 1 }";

        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .post("/posts");

        response.then().statusCode(201);
    }

    @Test
    public void getNonExistentPost_returns200_INTENTIONAL_FAIL() {
        Response response = RestAssured.given()
                .when()
                .get("/posts/9999999");

        // Intentionally asserting 200 — real response for a non-existent
        // resource is 404 — to guarantee a real failure for the Failure
        // Explainer to catch
        response.then().statusCode(200);
    }
}