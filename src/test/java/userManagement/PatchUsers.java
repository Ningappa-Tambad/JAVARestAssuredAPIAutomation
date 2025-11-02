package userManagement;

import core.StatusCode;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import utils.ExtentReport;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class PatchUsers {

    @Test
    public void validatePATCHWithString()
    {

        Response response=given()
                .header("Content-type","application/json")
                .header("x-api-key","reqres-free-v1")
                .body("{\"name\":\"raj\"}")
                .when()
                .patch("https://reqres.in/api/users/2");

        assertEquals(response.getStatusCode(), StatusCode.SUCCESS.code);
        System.out.println("VALIDATED patch WITH STRING:");
        System.out.println(response.getBody().asString());
    }
}
