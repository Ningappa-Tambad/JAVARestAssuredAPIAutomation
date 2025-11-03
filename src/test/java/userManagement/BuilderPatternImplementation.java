package userManagement;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.hasSize;

public class BuilderPatternImplementation {


    private RequestSpecification requestSpec;
    private ResponseSpecification responseSpec;

    @Test(groups = "SmokeSuite")
    public void validateTotalCommentsSize()
    {
     //   RestAssured.baseURI="https://jsonplaceholder.typicode.com";

        RequestSpecification requestSpecification= getRequestSpecificationBuilder(
                "1","application/json");

        given()
                .spec(requestSpec)
                .when()
                .get("/posts")
                .then()
                .spec(getResponseSpecificationBuilder(200,
                        "application/json"));//use hamcrest matchers to validate that the response has items

    }

    private RequestSpecification getRequestSpecificationBuilder(String queryParam, String ContentType)
    {
       requestSpec= new RequestSpecBuilder()
                .setBaseUri("https://jsonplaceholder.typicode.com")
                .setContentType("application/json")
                .addQueryParam("userId",queryParam)
                .build();
       return requestSpec;
    }

    private ResponseSpecification getResponseSpecificationBuilder(int statusCode,
                                                                  String contentType)
    {
        responseSpec=new ResponseSpecBuilder()
                .expectStatusCode(statusCode)
                .expectContentType(contentType)
                .build();
        return responseSpec;
    }


}
