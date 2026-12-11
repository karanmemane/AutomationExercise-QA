
package com.karan.automation.utils;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Helper for creating and deleting test user accounts
 * through AutomationExercise REST APIs.
 */
public class AccountApiHelper {

    private static final String CREATE_ACCOUNT_URL =
            "https://automationexercise.com/api/createAccount";

    private static final String DELETE_ACCOUNT_URL =
            "https://automationexercise.com/api/deleteAccount";

    private static final HttpClient HTTP_CLIENT =
            HttpClient.newBuilder()
                    .connectTimeout(Duration.ofSeconds(15))
                    .build();

    // Test user details
    public record TestUser(
            String name,
            String email,
            String password,
            String firstName,
            String lastName,
            String company,
            String address1,
            String address2,
            String country,
            String state,
            String city,
            String zipcode,
            String mobileNumber) {
    }

    /**
     * Creates a unique user account through API.
     */
    public static TestUser createUniqueUser() {

        long timestamp = System.currentTimeMillis();

        String name = "Karan Test";
        String email = "karan.auto." + timestamp + "@example.com";
        String password = "Test@" + timestamp;

        String firstName = "Karan";
        String lastName = "Test";
        String company = "Test Company";
        String address1 = "123 Test Street";
        String address2 = "Apt 456";
        String country = "United States";
        String state = "Test State";
        String city = "Test City";
        String zipcode = "12345";
        String mobileNumber = "1234567890";

        Map<String, String> params = new LinkedHashMap<>();

        params.put("name", name);
        params.put("email", email);
        params.put("password", password);
        params.put("title", "Mr");
        params.put("birth_date", "1");
        params.put("birth_month", "1");
        params.put("birth_year", "2000");

        params.put("firstname", firstName);
        params.put("lastname", lastName);
        params.put("company", company);
        params.put("address1", address1);
        params.put("address2", address2);
        params.put("country", country);
        params.put("zipcode", zipcode);
        params.put("state", state);
        params.put("city", city);
        params.put("mobile_number", mobileNumber);

        String formBody = encodeForm(params);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(CREATE_ACCOUNT_URL))
                .timeout(Duration.ofSeconds(20))
                .header(
                        "Content-Type",
                        "application/x-www-form-urlencoded")
                .POST(HttpRequest.BodyPublishers.ofString(formBody))
                .build();

        try {

            HttpResponse<String> response = HTTP_CLIENT.send(
                    request,
                    HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200 ||
                    !response.body().contains("User created!")) {

                throw new RuntimeException(
                        "Failed to create test user. Status: "
                                + response.statusCode()
                                + ", Body: " + response.body());
            }

            System.out.println(
                    "Test user created successfully: " + email);

            return new TestUser(
                    name,
                    email,
                    password,
                    firstName,
                    lastName,
                    company,
                    address1,
                    address2,
                    country,
                    state,
                    city,
                    zipcode,
                    mobileNumber);

        } catch (IOException | InterruptedException e) {

            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }

            throw new RuntimeException(
                    "Error calling createAccount API", e);
        }
    }

    /**
     * Deletes a test user account through API.
     */
    public static void deleteUser(String email, String password) {

        Map<String, String> params = new LinkedHashMap<>();

        params.put("email", email);
        params.put("password", password);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(DELETE_ACCOUNT_URL))
                .timeout(Duration.ofSeconds(20))
                .header(
                        "Content-Type",
                        "application/x-www-form-urlencoded")
                .method(
                        "DELETE",
                        HttpRequest.BodyPublishers.ofString(
                                encodeForm(params)))
                .build();

        try {

            HttpResponse<String> response = HTTP_CLIENT.send(
                    request,
                    HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                System.err.println(
                        "Warning: Account deletion API returned status: "
                                + response.statusCode());
            }

        } catch (IOException | InterruptedException e) {

            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }

            System.err.println(
                    "Warning: API cleanup failed for "
                            + email + ": " + e.getMessage());
        }
    }

    /**
     * Encodes API parameters into form data.
     */
    private static String encodeForm(Map<String, String> params) {

        return params.entrySet().stream()
                .map(entry ->
                        URLEncoder.encode(
                                entry.getKey(),
                                StandardCharsets.UTF_8)
                                + "="
                                + URLEncoder.encode(
                                        entry.getValue(),
                                        StandardCharsets.UTF_8))
                .collect(Collectors.joining("&"));
    }
}
