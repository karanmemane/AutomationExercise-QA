package com.karan.automation.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class ApiTest1 {

    @Test
    public void getAllProductsList() {
        RestAssured.baseURI = "https://automationexercise.com";

        Response response = given()
                .when()
                .get("/api/productsList")
                .then()
                .statusCode(200)
                .extract()
                .response();

        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.asString());

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertTrue(response.asString().contains("products"), "Response should contain products list");
    }
}
