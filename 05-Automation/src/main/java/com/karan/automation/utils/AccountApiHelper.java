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
 * Helper for seeding and cleaning up test user accounts via AutomationExercise REST APIs.
 * Eliminates manual account creation and keeps UI tests independent.
 */
public class AccountApiHelper {

    private static final String CREATE_ACCOUNT_URL = "https://automationexercise.com/api/createAccount";
    private static final String DELETE_ACCOUNT_URL = "https://automationexercise.com/api/deleteAccount";

    private static final HttpClient HTTP_CLIENT = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(15))
            .build();

    public record TestUser(String name, String email, String password) {}

    /**
     * Creates a unique user account via API and returns its credentials.
     */
    public static TestUser createUniqueUser() {
        long timestamp = System.currentTimeMillis();
        String name = "Karan Test";
        String email = "karan.auto." + timestamp + "@example.com";
        String password = "Test@" + timestamp;

        Map<String, String> params = new LinkedHashMap<>();
        params.put("name", name);
        params.put("email", email);
        params.put("password", password);
        params.put("title", "Mr");
        params.put("birth_date", "1");
        params.put("birth_month", "1");
        params.put("birth_year", "2000");
        params.put("firstname", "Karan");
        params.put("lastname", "Test");
        params.put("company", "Test Company");
        params.put("address1", "123 Test Street");
        params.put("address2", "Apt 456");
        params.put("country", "United States");
        params.put("zipcode", "12345");
        params.put("state", "Test State");
        params.put("city", "Test City");
        params.put("mobile_number", "1234567890");

        String formBody = encodeForm(params);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(CREATE_ACCOUNT_URL))
                .timeout(Duration.ofSeconds(20))
                .header("Content-Type", "application/x-www-form-urlencoded")
                .POST(HttpRequest.BodyPublishers.ofString(formBody))
                .build();

        try {
            HttpResponse<String> response = HTTP_CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200 || !response.body().contains("User created!")) {
                throw new RuntimeException(
                        "Failed to create test user via API. Status: " + response.statusCode()
                                + ", Body: " + response.body());
            }
            return new TestUser(name, email, password);
        } catch (IOException | InterruptedException e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            throw new RuntimeException("Error calling createAccount API", e);
        }
    }

    /**
     * Deletes a user account via API (best-effort cleanup).
     */
    public static void deleteUser(String email, String password) {
        Map<String, String> params = new LinkedHashMap<>();
        params.put("email", email);
        params.put("password", password);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(DELETE_ACCOUNT_URL))
                .timeout(Duration.ofSeconds(20))
                .header("Content-Type", "application/x-www-form-urlencoded")
                .method("DELETE", HttpRequest.BodyPublishers.ofString(encodeForm(params)))
                .build();

        try {
            HTTP_CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException | InterruptedException e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            System.err.println("Warning: API cleanup failed for " + email + ": " + e.getMessage());
        }
    }

    private static String encodeForm(Map<String, String> params) {
        return params.entrySet().stream()
                .map(entry -> URLEncoder.encode(entry.getKey(), StandardCharsets.UTF_8)
                        + "=" + URLEncoder.encode(entry.getValue(), StandardCharsets.UTF_8))
                .collect(Collectors.joining("&"));
    }
}
