package com.jsonplaceholder.tests.base;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import com.jsonplaceholder.config.ApiConfig;

/**
 * Base test class with setup and teardown methods
 */
public class BaseTest {
    
    @BeforeMethod
    public void setUp() {
        RestAssured.baseURI = ApiConfig.BASE_URL;
        System.out.println("Test Setup: Base URL set to " + ApiConfig.BASE_URL);
    }

    @AfterMethod
    public void tearDown() {
        RestAssured.reset();
        System.out.println("Test Teardown: RestAssured reset");
    }
}
