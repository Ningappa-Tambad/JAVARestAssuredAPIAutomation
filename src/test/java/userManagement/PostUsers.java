package userManagement;

import core.StatusCode;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import utils.SoftAssertionUtil;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class PostUsers {

    @Test
    public void validatePostWithString()
    {
        Response response=given()
                .header("Content-type","application/json")
                .header("x-api-key","reqres-free-v1")
                .body("{\"name\":\"morpheus\",\"job\":\"leader\"}")
                .when()
                .post("https://reqres.in/api/users");

        assertEquals(response.getStatusCode(), StatusCode.CREATED.code);
        System.out.println("VALIDATED POST WITH STRING:");
        System.out.println(response.getBody().asString());
    }







}