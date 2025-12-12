package com.jsonplaceholder.config;

/**
 * Configuration constants for API testing
 */
public class ApiConfig {
    public static final String BASE_URL = "https://jsonplaceholder.typicode.com";
    public static final String USERS_ENDPOINT = "/users";
    public static final String TODOS_ENDPOINT = "/todos";
    public static final String REQUEST_TIMEOUT = "5000";
    public static final String CONTENT_TYPE_JSON = "application/json";
    
    // Response codes
    public static final int STATUS_OK = 200;
    public static final int STATUS_CREATED = 201;
    public static final int STATUS_NO_CONTENT = 204;
    public static final int STATUS_BAD_REQUEST = 400;
    public static final int STATUS_NOT_FOUND = 404;
    public static final int STATUS_UNPROCESSABLE_ENTITY = 422;
    public static final int STATUS_INTERNAL_SERVER_ERROR = 500;
}
