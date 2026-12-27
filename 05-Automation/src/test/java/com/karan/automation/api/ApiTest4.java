package com.karan.automation.api;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class ApiTest4 {
    @Test
    public void putToAllBrandsList() {
        RestAssured.baseURI = "https://automationexercise.com";

        Response response = given()
                .when()
                .put("/api/brandsList")
                .then()
                .statusCode(200)
                .extract()
                .response();
        System.out.println("Status code " + response.getStatusCode());
        System.out.println("Content Type" + response.getContentType());
        System.out.println("Response Body" + response.asString());

        JsonPath json = new JsonPath(response.asString());
        Assert.assertEquals(json.getInt("responseCode"), 405);
        Assert.assertEquals(json.getString("message"), "This request method is not supported.");

    }
}
