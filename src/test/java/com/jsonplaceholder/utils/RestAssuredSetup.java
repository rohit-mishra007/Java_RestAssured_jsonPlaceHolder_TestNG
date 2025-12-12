package com.jsonplaceholder.utils;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import com.jsonplaceholder.config.ApiConfig;

/**
 * Utility class for setting up RestAssured specifications
 */
public class RestAssuredSetup {
    
    /**
     * Get default request specification with base configurations
     */
    public static RequestSpecification getDefaultRequestSpec() {
        return RestAssured.given()
                .baseUri(ApiConfig.BASE_URL)
                .contentType(ApiConfig.CONTENT_TYPE_JSON)
                .accept(ApiConfig.CONTENT_TYPE_JSON)
                .log().all();
    }

    /**
     * Get request specification with authentication if needed
     */
    public static RequestSpecification getAuthenticatedRequestSpec() {
        return RestAssured.given()
                .baseUri(ApiConfig.BASE_URL)
                .contentType(ApiConfig.CONTENT_TYPE_JSON)
                .accept(ApiConfig.CONTENT_TYPE_JSON)
                .log().all();
    }

    /**
     * Reset RestAssured configuration to defaults
     */
    public static void resetRestAssured() {
        RestAssured.reset();
    }
}
