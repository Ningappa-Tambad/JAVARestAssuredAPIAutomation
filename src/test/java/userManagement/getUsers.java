package userManagement;

import core.StatusCode;
import io.restassured.RestAssured;
import io.restassured.http.Cookies;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.http.Cookie;
import org.json.simple.JSONArray;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import utils.JsonReader;
import utils.PropertyReader;
import utils.SoftAssertionUtil;

import java.io.IOException;
import java.text.ParseException;
import java.util.Iterator;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.text.IsEmptyString.isEmptyString;

import static org.hamcrest.Matchers.*;
import static org.testng.Assert.assertEquals;
import static utils.JsonReader.getJsonArray;


public class getUsers {

    @Test(groups="SmokeSuite")
    public void getUsersData() {

        given()
        .header("x-api-key","reqres-free-v1").

        baseUri("https://reqres.in/").
                when().get("https://reqres.in/api/users?page=2").
               then().
                assertThat().
                statusCode(200);
    }

    @Test(groups={"SmokeSuite","RegressionSuite"})
    public void validateTotalUsers() {

//SET abase URI for the API
        RestAssured.baseURI="https://jsonplaceholder.typicode.com";

        //send GET request to /todo/1 endpoint and valida te the response
        given()
                .header("x-api-key","reqres-free-v1")
                .queryParam("page",2)
                .queryParam("per_page",3)
                .when()
                .get("/todos/1")
                .then()
                .statusCode(200)
                .body(not(isEmptyString()))
                .body("title", equalTo("delectus aut autem"))
                .body("id", equalTo(1));
    }

    @Test(groups="RegressionSuite")
    public void validateResponseHasItems()
    {
        RestAssured.baseURI="https://jsonplaceholder.typicode.com";

        Response response=given()
                .when()
                .get("/posts")
                .then()
                .extract().response();

        //use hamcrest matchers to validate that the response has items

        assertThat(response.jsonPath().getList("title"),hasItems("sunt aut facere repellat provident" +
                " occaecati excepturi optio reprehenderit"));

    }

    @Test(groups = "SmokeSuite")
    public void validateTotalCommentsSize()
    {
        RestAssured.baseURI="https://jsonplaceholder.typicode.com";

        Response response=given()
                .when()
                .get("/comments")
                .then()
                .extract().response();

        //use hamcrest matchers to validate that the response has items

        assertThat(response.jsonPath().getList("id"),hasSize(500));
    }

//    @Test
//    public void validateUserEmailsUsingContains()
//    {
//        RestAssured.baseURI="https://jsonplaceholder.typicode.com";
//
//        Response response=given()
//                .when()
//                .get("/comments?page=1")
//                .then()
//                .extract().response();
//
//        List<String> expectedEmails= Arrays.asList("Eliseo@gardner.biz",
//                "Jayne_Kuhic@sydney.com","Nikita@garfield.biz");
//        assertThat(response.jsonPath().getList("email"),
//                containsInAnyOrder(expectedEmails.toArray(new String[0])));
//    }

    @Test(groups = "RegressionSuite")
    public void validateAllTheValuesForFirstuser()
    {
        RestAssured.baseURI="https://reqres.in/";
        Response response=given()
                .when()
                .get("/api/users?page=2")
                .then()
                .extract().response();
        //response.then().body("data",hasSize(6));

        response.then().body("data[1].id",equalTo(8));
        response.then().body("data[1].email",equalTo("lindsay.ferguson@reqres.in"));
        response.then().body("data[1].first_name",equalTo("Lindsay"));
        response.then().body("data[1].last_name",equalTo("Ferguson"));
        response.then().body("data[1].avatar",equalTo("https://reqres.in/img/faces/8-image.jpg"));
    }

    @Test
    public void TestUserWithSingleQueryParam()
    {
        Response response=
                given()
                        .queryParam("page",2)
                .header("x-api-key","reqres-free-v1")
                .when()
                .get("https://reqres.in/api/users?page=2");
               int actualStatusCode= response.getStatusCode();
        assertThat(actualStatusCode,equalTo(200));
    }

    @Test
    public void TestUserWithMultipleQueryParam()
    {
        Response response=
                given()
                        .queryParam("page",2)
                        .queryParam("per_page",3)
                        .header("x-api-key","reqres-free-v1")
                        .when()
                        .get("https://reqres.in/api/users?page=2&per_page=3");
        int actualStatusCode= response.getStatusCode();
        assertThat(actualStatusCode,equalTo(200));

        //assert that response contains 3 users
        response.then().body("data",hasSize(3));
    }

    @Test
    public void TestUserWithSinglePathParam()
    {
        Response response=
                given()
                        .pathParam("id",1)
                        .when()
                        .get("https://jsonplaceholder.typicode.com/comments/{id}");
        int actualStatusCode= response.getStatusCode();
        assertThat(actualStatusCode,equalTo(200));
        System.out.println(response.body().asString());
    }

//    @Test
//    public void testCreateUserWithFormParam()
//    {
//        Response response=
//                given()
//                        .contentType("application/x-www-form-urlencoded")
//                        .formParam("name","John Doe")
//                        .formParam("job","Developer")
//                        .when()
//                        .post("https://reqres.in/api/users")
//                        .then()
//                        .statusCode(201)
//                        .extract().response();
//
//        response.then().body("name",equalTo("John Doe"));
//        response.then().body("job",equalTo("Developer"));
//
//    }
//    @Test
//    public void getUserListWithHeader()
//    {
//        given()
//                .header("content-type","application/json")
//                .when()
//                .get("https://reqres.in/api/users?page=2")
//                .then()
//                .assertThat()
//                .statusCode(200);
//    }
//
//    @Test
//    public void TestWithTwoHeaders()
//    {
//        String token="eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VybmFtZSI6ImFkbWluIiwicm9sZSI6ImFkbWluIiwiaWF0IjoxNjg4NjU2MDIyfQ.DXK1Y8h7agk9wH7zX3vU5pN0kG6Y5b4vQZt8nX9K3r4";
//        given()
//                .header("Authorization","Bearer" + token)
//                .header("Content-type","application/json")
//                .when()
//                .get("https://reqres.in/api/users?page=2")
//                .then()
//                .assertThat()
//                .statusCode(200);
//    }

    @Test
    public void testFetchHeaders()
    {
        Response response=
                given()
                        .when()
                        .get("https://reqres.in/api/users?page=2")
                        .then()
                        .extract().response();

        Headers headers=response.getHeaders();
       for(Header h: headers)
       {
           if(h.getName().contains("Server")) {
               System.out.println(h.getName() + " : " + h.getValue());
               assertThat(h.getValue(), equalTo("cloudflare"));
               System.out.println("Test fetch header executed successfully");
           }
       }
    }

//    @Test
//    public void TestuserCookies()
//    {
//        Cookie cookie=new Cookie.Builder("Cookievalue1","Cookievalue2")
//                .setComment("Using cookie key")
//                .build();
//
//        given()
//                .cookie(cookie)
//                .when()
//                .get("https://reqres.in/api/users?page=2")
//                .then()
//                .assertThat()
//                .statusCode(200);
//
//
//    }

    @Test
    public void testFetchCookies() {

        Response response =
                given()
                        .when()
                        .get("https://reqres.in/api/users?page=2")
                        .then()
                        .extract().response();

        Map<String,String> cookies = response.getCookies();
        Cookies allCookies1 = response.getDetailedCookies();
      //  assertThat(cookies, hasKey(""->ANYTHING));
      //  assertThat(cookies,hasKey("ABCDEF123456"));
        System.out.println("Test fetch cookies executed successfully");
    }




    @Test
    public void validateDeleteByID()
    {
        RestAssured.baseURI="https://reqres.in";
        Response response=given()
                .header("x-api-key","reqres-free-v1")
                .delete("/api/users/2");
        int actualStatusCode=response.getStatusCode();
       assertEquals(actualStatusCode,actualStatusCode, StatusCode.NO_CONTENT.code);
        assertEquals(response.body().asString(),"");
        System.out.println("Validate delete by ID executed successfully");
    }




    @Test
    public void validateDataFromPropertiesFile() {
        String baseURL = PropertyReader.propertyReader("config.properties", "baseURI");
        System.out.println("Base URL from properties file is: " + baseURL);

        Response response = given()
                .when()
                .get(baseURL);

        int actualStatusCode = response.getStatusCode();
        //assertThat(actualStatusCode, equalTo(200));
      //  response.then().body("authenticated", equalTo(true));
        System.out.println("GETTING DATA FROM PROPERTIES FILE EXECUTED SUCCESSFULLY");
    }

    @Test
    public void validateFromProperties_TestData() throws IOException, ParseException, org.json.simple.parser.ParseException {
        String baseURL = PropertyReader.propertyReader("config.properties", "baseURI");
        String endPoint=JsonReader.getTestData("endPoint");


        String URL=baseURL+endPoint;
        System.out.println("Base URL from properties file is: " + URL);
        Response response = given()
                .when()
                .get(URL);

        int actualStatusCode = response.getStatusCode();
        //assertThat(actualStatusCode, equalTo(200));
        //  response.then().body("authenticated", equalTo(true));
        System.out.println("GETTING DATA FROM PROPERTIES FILE AND TEST DATA EXECUTED SUCCESSFULLY");
    }

    //hard Assert

    @Test
    public void validateStatusCode_HardAssert()
    {
        System.out.println("Hard Assert Test Started");
        Assert.assertFalse(false);
        Assert.assertTrue(true);
        System.out.println("Hard Assert Test End");
    }

    @Test
    public void validateSoftAssert()
    {
        SoftAssert softAssert=new SoftAssert();
        System.out.println(" Soft Assert Test Started");
        softAssert.assertTrue(true);
        softAssert.assertTrue(true);
        softAssert.assertAll();
        System.out.println("soft Assert Test End");
    }


    @Test
    public void validatewWithSoftAssertUtil()
    {
        RestAssured.baseURI="https://reqres.in/";
        Response response=given()
                .when()
                .get("/api/users?page=2")
                .then()
                .extract().response();
        response.then().body("data",hasSize(6));

       // SoftAssertionUtil softAssertionUtil=new SoftAssertionUtil();
        SoftAssertionUtil.assertEquals(response.getStatusCode(),StatusCode.SUCCESS.code,
                "Status code is not matching");
        SoftAssertionUtil.assertAll();
        System.out.println("validate with Soft Assert Util executed successfully");

    }


    @DataProvider(name="testdata")
    public Object[][] testDataProvider() {
        return new Object[][] {
                {"1", "john"},
                {"2", "james"},
                {"3", "robert"}
        };
    }

    @Test(dataProvider = "testdata")
    @Parameters({"id", "name"})
    public void testEndpoint(String id, String name) {
        given()
                .header("x-api-key","reqres-free-v1")

                .queryParam("id", id)
                .queryParam("name", name)
                .when()
                .get("https://reqres.in/api/users")
                .then()
                .statusCode(200);
    }

    @Test
    public void getJsonArray1(String key) throws IOException, ParseException, org.json.simple.parser.ParseException {
        JsonReader.getJsonArrayData("languages",0);
    }

    @Test(groups="SmokeSuite")
    public void getJsonArrayData() throws IOException, ParseException, org.json.simple.parser.ParseException {
      //  JsonReader.getJsonArrayData("languages",1);
        JSONArray jsonArray=getJsonArray("contacts");
        Iterator<Object> iterator=jsonArray.iterator();
        while(iterator.hasNext())
        {
            System.out.println("Values in the array are: "+iterator.next());
        }

    }





}
