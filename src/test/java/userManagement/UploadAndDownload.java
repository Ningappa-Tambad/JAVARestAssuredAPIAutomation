package userManagement;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.io.File;

import static io.restassured.RestAssured.given;

@Test
public class UploadAndDownload {

    File file=new File(
            System.getProperty("user.dir")
                    + "/resources/TestData/FileToUpload.txt");

    Response response=given()
            .header("Content-type","application/json")
            .multiPart("file",file)
            .when()
            .post("https://reqres.in/api/users/2/upload");

}
