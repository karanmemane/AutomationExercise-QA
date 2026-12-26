package com.karan.automation.api;

import static io.restassured.RestAssured.given;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class ApiTest3 {

    @Test
    public void getAllBrandsListShouldReturn200AndBrandsList() {
        RestAssured.baseURI = "https://automationexercise.com";

        Response response = given()
                .when()
                .get("/api/brandsList")
                .then()
                .statusCode(200)
                .extract()
                .response();

        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Content-Type: " + response.getContentType());
        System.out.println("Response Body: " + response.asString());

        JsonPath json = new JsonPath(response.asString());
        Assert.assertEquals(json.getInt("responseCode"), 200);

        List<Object> brands = json.getList("brands");
        Assert.assertNotNull(brands, "brands list should not be null");
        Assert.assertFalse(brands.isEmpty(), "brands list should not be empty");
    }
}
