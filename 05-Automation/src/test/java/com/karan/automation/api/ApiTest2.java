package com.karan.automation.api;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class ApiTest2 {

    @Test
    public void postToAllProductsListShouldReturn405InBody() {
        RestAssured.baseURI = "https://automationexercise.com";

        Response response = given()
                .when()
                .post("/api/productsList")
                .then()
                .statusCode(200)
                .extract()
                .response();

        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Content-Type: " + response.getContentType());
        System.out.println("Response Body: " + response.asString());

        JsonPath json = new JsonPath(response.asString());
        Assert.assertEquals(json.getInt("responseCode"), 405);
        Assert.assertEquals(json.getString("message"), "This request method is not supported.");
    }
}