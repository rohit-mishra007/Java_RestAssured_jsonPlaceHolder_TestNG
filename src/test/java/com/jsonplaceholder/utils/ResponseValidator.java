package com.jsonplaceholder.utils;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import com.jsonplaceholder.pojo.User;

/**
 * Utility class for response validation and assertions
 */
public class ResponseValidator {
    
    /**
     * Validate that response has expected status code
     */
    public static boolean validateStatusCode(Response response, int expectedStatusCode) {
        return response.getStatusCode() == expectedStatusCode;
    }

    /**
     * Validate that response body contains expected field
     */
    public static boolean validateFieldExists(Response response, String fieldPath) {
        try {
            JsonPath jsonPath = response.jsonPath();
            Object value = jsonPath.get(fieldPath);
            return value != null;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Validate nested Address data
     */
    public static boolean validateAddressData(User user, String expectedStreet, String expectedCity) {
        if (user.getAddress() == null) {
            return false;
        }
        return user.getAddress().getStreet().equals(expectedStreet) &&
               user.getAddress().getCity().equals(expectedCity);
    }

    /**
     * Validate nested Geo data
     */
    public static boolean validateGeoData(User user, String expectedLat, String expectedLng) {
        if (user.getAddress() == null || user.getAddress().getGeo() == null) {
            return false;
        }
        return user.getAddress().getGeo().getLat().equals(expectedLat) &&
               user.getAddress().getGeo().getLng().equals(expectedLng);
    }

    /**
     * Validate nested Company data
     */
    public static boolean validateCompanyData(User user, String expectedCompanyName) {
        if (user.getCompany() == null) {
            return false;
        }
        return user.getCompany().getName().equals(expectedCompanyName);
    }

    /**
     * Get specific field value from response
     */
    public static Object getFieldValue(Response response, String fieldPath) {
        try {
            JsonPath jsonPath = response.jsonPath();
            return jsonPath.get(fieldPath);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Validate response contains valid JSON
     */
    public static boolean isValidJson(Response response) {
        try {
            response.jsonPath();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Validate response time
     */
    public static boolean validateResponseTime(Response response, long maxTimeInMs) {
        return response.getTime() <= maxTimeInMs;
    }
}
