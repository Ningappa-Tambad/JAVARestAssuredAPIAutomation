package userManagement;

import core.StatusCode;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import utils.JsonReader;

import java.io.IOException;
import java.text.ParseException;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.testng.Assert.assertEquals;

public class getPostmanEcho {

    @Test(groups = "SmokeSuite")
    public void validateResponseBodyUsingGetDigestAuth()
    {
        RestAssured.baseURI="https://postman-echo.com";

        Response response=given()
                .auth()
                .digest("postman","password")
                .when()
                .get("/digest-auth");

        int actualStatusCode=response.getStatusCode();
        assertEquals(actualStatusCode, StatusCode.SUCCESS.code);
        response.then().body("authenticated",equalTo(true));
        System.out.println("Validate response body using get digest auth executed successfully");
    }

    @Test(description="Validate the status code for get user endpoint with basic auth")
    public void validatebasicAuthDataUsingJsonData() throws IOException, ParseException, org.json.simple.parser.ParseException {

        String username= JsonReader.getTestData("username");
        String password= JsonReader.getTestData("password");

        System.out.println("Username from Json IS: "+username);
        System.out.println("Password from JSon IS: "+password);

        RestAssured.baseURI="https://postman-echo.com";

        Response response=given()
                .auth()
                .basic(username,password)
                .when()
                .get("/basic-auth");

        int actualStatusCode=response.getStatusCode();
        assertThat(actualStatusCode,equalTo(200));
        response.then().body("authenticated",equalTo(true));
        System.out.println("Validate response body using get basic auth executed successfully");
    }

}
