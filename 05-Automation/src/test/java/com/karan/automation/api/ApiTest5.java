package com.karan.automation.api;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class ApiTest5 {

    @Test
    public void postToSearchProductShouldReturnSearchedProductsList() {
        RestAssured.baseURI = "https://automationexercise.com";

        Response response = given()
                .formParam("search_product", "top")
                .when()
                .post("/api/searchProduct")
                .then()
                .statusCode(200)
                .extract()
                .response();

        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Content-Type: " + response.getContentType());
        System.out.println("Response Body: " + response.asString());

        JsonPath json = new JsonPath(response.asString());
        Assert.assertEquals(json.getInt("responseCode"), 200);
        Assert.assertFalse(json.getList("products").isEmpty(), "Searched products list should not be empty");
    }
}
