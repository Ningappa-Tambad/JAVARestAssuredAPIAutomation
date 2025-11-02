package userManagement;

import core.StatusCode;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class PutUsers

{

    @Test
    public void validatePutWithString()
    {
        Response response=given()
                .header("Content-type","application/json")
                .header("x-api-key","reqres-free-v1")
                .body("{\"name\":\"Ningappa\",\"job\":\"LeadSDET\"}")
                .when()
                .put("https://reqres.in/api/users/2");

        assertEquals(response.getStatusCode(), StatusCode.SUCCESS.code);
        System.out.println("VALIDATED PUT WITH STRING:");
        System.out.println(response.getBody().asString());
    }
}
