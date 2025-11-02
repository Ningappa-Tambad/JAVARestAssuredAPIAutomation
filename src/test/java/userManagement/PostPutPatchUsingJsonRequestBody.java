package userManagement;

import core.BaseTest;
import core.StatusCode;
import io.restassured.response.Response;
import org.apache.commons.io.IOUtils;
import org.testng.annotations.Test;
import utils.ExtentReport;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class PostPutPatchUsingJsonRequestBody extends BaseTest {


    public static FileInputStream FileInputStream(String requestBodyFileName)
    {
        FileInputStream fileInputStream;
        try{
           fileInputStream= new FileInputStream(
                    new File(
                            System.getProperty("user.dir")
                                    + "/resources/TestData/" +requestBodyFileName));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        return fileInputStream;
    }

    @Test
    public void validatePostWithJsonRequestBody() throws IOException {


       ExtentReport.extentlog= ExtentReport.extentreport
                .createTest("validatePOSTWithString",
                        "Validating POST user api with JSON request");
        Response response=given()
                .header("Content-type","application/json")
                .header("x-api-key","reqres-free-v1")
                .body(IOUtils.toString(FileInputStream("PostRequestBodyUsingJson.json")

                ))
                .when()
                .post("https://reqres.in/api/users");

        assertEquals(response.getStatusCode(), StatusCode.CREATED.code);
        System.out.println("VALIDATED POST WITH STRING:");
        System.out.println(response.getBody().asString());
    }

    @Test
    public void validatePatchWIthUsingJSon() throws IOException {

        ExtentReport.extentlog= ExtentReport.extentreport
                .createTest("validatePATCHWithString",
                        "Validating PATCH user api with PATCH request");
        Response response=given()
                .header("Content-type","application/json")
                .header("x-api-key","reqres-free-v1")
                .body(IOUtils.toString(FileInputStream(
                        "PatchRequestBodyUsingJson.json")))
                .when()
                .patch("https://reqres.in/api/users/2");

        assertEquals(response.getStatusCode(), StatusCode.SUCCESS.code);
        System.out.println("VALIDATED PATCH WITH JSON:");
        System.out.println(response.getBody().asString());
    }

    @Test
    public void validatePutRequestusingJson() throws IOException {

        ExtentReport.extentlog= ExtentReport.extentreport
                .createTest("validatePATCHWithString",
                        "Validating PUT user api with PUT request");
        Response response=given()
                .header("Content-type","application/json")
                .header("x-api-key","reqres-free-v1")
                .body(IOUtils.toString(FileInputStream(
                        "PutRequestBodyUsingJson.json")))
                .when()
                .put("https://reqres.in/api/users/2");

        assertEquals(response.getStatusCode(), StatusCode.SUCCESS.code);
        System.out.println("VALIDATED PUT WITH STRING:");
        System.out.println(response.getBody().asString());
    }



}
