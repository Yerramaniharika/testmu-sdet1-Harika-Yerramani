package tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ApiTests {

    @BeforeClass
    public void setup() {
        // Public demo API standing in for TestMu's real API — swap
        // baseURI for your actual endpoint when available
        RestAssured.baseURI = "https://reqres.in/api";
    }

    @Test
    public void getUsers_returns200() {
        Response response = RestAssured.given()
                .header("x-api-key", "reqres-free-v1")
                .when()
                .get("/users?page=1");

        response.then().statusCode(200);
    }

    @Test
    public void getSingleUser_returnsCorrectSchema() {
        Response response = RestAssured.given()
                .header("x-api-key", "reqres-free-v1")
                .when()
                .get("/users/2");

        response.then()
                .statusCode(200)
                .body("data.id", org.hamcrest.Matchers.equalTo(2));
    }

    @Test
    public void createUser_returns201() {
        String requestBody = "{ \"name\": \"morpheus\", \"job\": \"leader\" }";

        Response response = RestAssured.given()
                .header("x-api-key", "reqres-free-v1")
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .post("/users");

        response.then().statusCode(201);
    }

    @Test
    public void getNonExistentUser_returns404_INTENTIONAL_FAIL() {
        Response response = RestAssured.given()
                .header("x-api-key", "reqres-free-v1")
                .when()
                .get("/users/9999");

        // Intentionally asserting 200 when the real response is 404 —
        // guarantees a real failure for the Failure Explainer to catch
        response.then().statusCode(200);
    }
}