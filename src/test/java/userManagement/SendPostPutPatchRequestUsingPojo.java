package userManagement;

import core.StatusCode;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import pojo.PostRequestBody;
import pojo.cityRequest;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class SendPostPutPatchRequestUsingPojo {


    @Test
    public void validatePostWithJsonRequestBody() throws IOException {


       PostRequestBody postRequest=new PostRequestBody();
       postRequest.setName("morpheus");
         postRequest.setJob("leader");

        Response response=given()
                .header("Content-type","application/json")
                .header("x-api-key","reqres-free-v1")
                .body(postRequest)
                .when()
                .post("https://reqres.in/api/users");

        assertEquals(response.getStatusCode(), StatusCode.CREATED.code);
        System.out.println("SENT POST REQUEST BODY WITH POJO CLASS:");
        System.out.println(response.getBody().asString());
    }

    @Test
    public void validatePostWithJsonRequestBodyUsingLists() throws IOException {

        List<String> langauges1=new ArrayList<>();
        langauges1.add("Java");
        langauges1.add("Python");

        PostRequestBody postRequest=new PostRequestBody();
        postRequest.setName("morpheus");
        postRequest.setJob("leader");
        postRequest.setLangauges(langauges1);

        Response response=given()
                .header("Content-type","application/json")
                .header("x-api-key","reqres-free-v1")
                .body(postRequest)
                .when()
                .post("https://reqres.in/api/users");

        assertEquals(response.getStatusCode(), StatusCode.CREATED.code);
        System.out.println("SENT POST REQUEST BODY WITH POJO CLASS USING LISTS:");
        System.out.println(response.getBody().asString());
    }


    @Test
    public void validatePutRequestusingPojo() throws IOException {

        PostRequestBody putRequest=new PostRequestBody();
        putRequest.setName("Ningappa");
        putRequest.setJob("Lead SDET");
        Response response=given()
                .header("Content-type","application/json")
                .header("x-api-key","reqres-free-v1")
                .body(putRequest)
                .when()
                .put("https://reqres.in/api/users/2");

        assertEquals(response.getStatusCode(), StatusCode.SUCCESS.code);
        System.out.println("VALIDATED PUT WITH POJO CLASS:");
        System.out.println(response.getBody().asString());
    }

    @Test
    public void validatePatchWIthUsingJSon() throws IOException {


        PostRequestBody patchRequest=new PostRequestBody();
        patchRequest.setName("Avyaan");


        Response response=given()
                .header("Content-type","application/json")
                .header("x-api-key","reqres-free-v1")
                .body(patchRequest)
                .when()
                .patch("https://reqres.in/api/users/2");


        assertEquals(response.getStatusCode(), StatusCode.SUCCESS.code);
        System.out.println("VALIDATED PATCH WITH POJO OBJECT:");
        System.out.println(response.getBody().asString());
    }

    @Test
    public void validatePostWithJsonRequestBodyUsingListObjects() throws IOException {

        List<String> langauges1=new ArrayList<>();
        langauges1.add("Java");
        langauges1.add("Python");

        cityRequest  cityRequest1=new cityRequest();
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
        postRequest.setLangauges(Collections.singletonList("langauges1"));
        postRequest.setCity(cities);

        Response response=given()
                .header("Content-type","application/json")
                .header("x-api-key","reqres-free-v1")
                .body(postRequest)
                .when()
                .post("https://reqres.in/api/users");

        assertEquals(response.getStatusCode(), StatusCode.CREATED.code);
        System.out.println("SENT POST REQUEST BODY WITH POJO CLASS USING LISTS OBJECTS:");
        System.out.println(response.getBody().asString());
    }
}
