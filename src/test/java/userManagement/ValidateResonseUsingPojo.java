package userManagement;

import core.StatusCode;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import pojo.PostRequestBody;
import pojo.cityRequest;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class ValidateResonseUsingPojo {

    @Test
    public void validatePutResponsetusingPojo() throws IOException {


        String job="Lead SDET";
        PostRequestBody putRequest=new PostRequestBody();
        putRequest.setName("Ningappa");
        putRequest.setJob("Lead SDET");
        Response response=given()
                .header("Content-type","application/json")
                .header("x-api-key","reqres-free-v1")
                .body(putRequest)
                .when()
                .put("https://reqres.in/api/users/2");
                PostRequestBody responseBody=response.as(PostRequestBody.class);

        System.out.println(responseBody.getJob());
        assertEquals(responseBody.getJob(),job);

        assertEquals(response.getStatusCode(), StatusCode.SUCCESS.code);
        System.out.println("VALIDATED RESPONSE WITH POJO CLASS:");
    }

    @Test
    public void validatePostWithJsonResponseodyUsingPojo() throws IOException {


        String name="Bangalore";
        String temperature="30";

        List<String> langauges=new ArrayList<>();
        langauges.add("Java");
        langauges.add("Python");

        cityRequest cityRequest1=new cityRequest();
        cityRequest1.setName("Bangalore");
        cityRequest1.setTemperature("30");

        cityRequest cityRequest2=new cityRequest();
        cityRequest2.setName("Chennai");
        cityRequest2.setTemperature("32");

        List<cityRequest> cities=new ArrayList<>();
        cities.add(cityRequest1);
        cities.add(cityRequest2);

        PostRequestBody postRequest=new PostRequestBody();
        postRequest.setName("morpheus");
        postRequest.setJob("leader");
       postRequest.setLangauges(langauges);
        postRequest.setCity(cities);

        Response response=given()
                .header("Content-type","application/json")
                .header("x-api-key","reqres-free-v1")
                .body(postRequest)
                .when()
                .post("https://reqres.in/api/users");
        PostRequestBody responseBody=response.as(PostRequestBody.class);

        //VERIFY CITYNAME AND TEMPERATURE FROM RESPONSE BODY
        assertEquals(responseBody.getCity().get(0).getName(),name);
        assertEquals(responseBody.getCity().get(0).getTemperature(),temperature);



        assertEquals(response.getStatusCode(), StatusCode.CREATED.code);
        System.out.println("RESPONSE BODY VERIFIED USING POJO CLASS:");
        System.out.println(response.getBody().asString());
    }
}
