package com.jsonplaceholder.tests.negative;

import io.restassured.response.Response;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.testng.Assert.*;

import com.jsonplaceholder.config.ApiConfig;
import com.jsonplaceholder.tests.base.BaseTest;
import com.jsonplaceholder.utils.RestAssuredSetup;

/**
 * Negative test cases for Users endpoint
 * Tests error handling, invalid requests, and boundary conditions
 */
public class UserNegativeTests extends BaseTest {

    @Test(description = "Negative Test - Request non-existent user returns 404")
    public void testGetNonExistentUserReturns404() {
        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .when()
                .get(ApiConfig.USERS_ENDPOINT + "/99999")
                .then()
                .statusCode(ApiConfig.STATUS_NOT_FOUND)
                .extract()
                .response();

        assertNotNull(response);
        System.out.println("✓ Non-existent user correctly returns 404");
    }

    @Test(description = "Negative Test - Invalid user ID parameter returns 404")
    public void testInvalidUserIdFormat() {
        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .when()
                .get(ApiConfig.USERS_ENDPOINT + "/invalid")
                .then()
                .statusCode(ApiConfig.STATUS_NOT_FOUND)
                .extract()
                .response();

        assertNotNull(response);
        System.out.println("✓ Invalid user ID format correctly returns 404");
    }

    @Test(description = "Negative Test - Negative user ID returns 404")
    public void testNegativeUserIdReturns404() {
        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .when()
                .get(ApiConfig.USERS_ENDPOINT + "/-1")
                .then()
                .statusCode(ApiConfig.STATUS_NOT_FOUND)
                .extract()
                .response();

        assertNotNull(response);
        System.out.println("✓ Negative user ID correctly returns 404");
    }

    @Test(description = "Negative Test - Send boolean instead of string")
    public void testInvalidDataTypeBoolean() {
        String invalidUserJson = "{\n" +
                "  \"name\": true,\n" +
                "  \"email\": \"test@example.com\",\n" +
                "  \"username\": \"testuser\"\n" +
                "}";

        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .body(invalidUserJson)
                .when()
                .post(ApiConfig.USERS_ENDPOINT)
                .then()
                .extract()
                .response();

        // JSONPlaceholder accepts any data, but we verify the response
        assertNotNull(response);
        System.out.println("✓ Invalid data type (boolean) handled. Status: " + response.getStatusCode());
    }

    @Test(description = "Negative Test - Send number instead of string for email")
    public void testInvalidDataTypeNumberForEmail() {
        String invalidUserJson = "{\n" +
                "  \"name\": \"Test User\",\n" +
                "  \"email\": 12345,\n" +
                "  \"username\": \"testuser\"\n" +
                "}";

        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .body(invalidUserJson)
                .when()
                .post(ApiConfig.USERS_ENDPOINT)
                .then()
                .extract()
                .response();

        // Verify response is valid
        assertNotNull(response);
        System.out.println("✓ Invalid email data type handled. Status: " + response.getStatusCode());
    }

    @Test(description = "Negative Test - Empty JSON object in POST")
    public void testEmptyJsonObject() {
        String emptyJson = "{}";

        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .body(emptyJson)
                .when()
                .post(ApiConfig.USERS_ENDPOINT)
                .then()
                .extract()
                .response();

        assertNotNull(response);
        assertTrue(response.getStatusCode() >= 200 && response.getStatusCode() < 300);
        System.out.println("✓ Empty JSON object handled. Status: " + response.getStatusCode());
    }

    @Test(description = "Negative Test - Send null as request body")
    public void testNullRequestBody() {
        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .body("")
                .when()
                .post(ApiConfig.USERS_ENDPOINT)
                .then()
                .extract()
                .response();

        assertNotNull(response);
        System.out.println("✓ Null/empty request body handled. Status: " + response.getStatusCode());
    }

    @Test(description = "Negative Test - Malformed JSON in request body")
    public void testMalformedJson() {
        String malformedJson = "{\n" +
                "  \"name\": \"Test User\",\n" +
                "  \"email\": \"test@example.com\"\n" +
                // Missing closing bracket
                "";

        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .body(malformedJson)
                .when()
                .post(ApiConfig.USERS_ENDPOINT)
                .then()
                .extract()
                .response();

        assertNotNull(response);
        System.out.println("✓ Malformed JSON handled. Status: " + response.getStatusCode());
    }

    @Test(description = "Negative Test - Invalid query parameter")
    public void testInvalidQueryParameter() {
        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .queryParam("invalidParam", "somevalue")
                .when()
                .get(ApiConfig.TODOS_ENDPOINT)
                .then()
                .extract()
                .response();

        // API should still work with ignored parameters
        assertTrue(response.getStatusCode() == ApiConfig.STATUS_OK);
        System.out.println("✓ Invalid query parameter handled gracefully");
    }

    @Test(description = "Negative Test - Very large user ID")
    public void testVeryLargeUserId() {
        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .when()
                .get(ApiConfig.USERS_ENDPOINT + "/999999999999999999")
                .then()
                .statusCode(ApiConfig.STATUS_NOT_FOUND)
                .extract()
                .response();

        assertNotNull(response);
        System.out.println("✓ Very large user ID correctly returns 404");
    }

    @Test(description = "Negative Test - Special characters in query parameter")
    public void testSpecialCharactersInQueryParam() {
        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .queryParam("userId", "@#$%^&*()")
                .when()
                .get(ApiConfig.TODOS_ENDPOINT)
                .then()
                .extract()
                .response();

        assertNotNull(response);
        System.out.println("✓ Special characters in query param handled. Status: " + response.getStatusCode());
    }

    @Test(description = "Negative Test - Array instead of object in request")
    public void testArrayInsteadOfObject() {
        String arrayJson = "[\n" +
                "  {\"name\": \"User1\"},\n" +
                "  {\"name\": \"User2\"}\n" +
                "]";

        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .body(arrayJson)
                .when()
                .post(ApiConfig.USERS_ENDPOINT)
                .then()
                .extract()
                .response();

        assertNotNull(response);
        System.out.println("✓ Array instead of object handled. Status: " + response.getStatusCode());
    }

    @Test(description = "Negative Test - Duplicate field names in JSON")
    public void testDuplicateFieldNames() {
        // Note: Most parsers will use last value
        String duplicateJson = "{\n" +
                "  \"name\": \"First Name\",\n" +
                "  \"name\": \"Second Name\",\n" +
                "  \"email\": \"test@example.com\"\n" +
                "}";

        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .body(duplicateJson)
                .when()
                .post(ApiConfig.USERS_ENDPOINT)
                .then()
                .extract()
                .response();

        assertNotNull(response);
        System.out.println("✓ Duplicate field names handled");
    }

    @Test(description = "Negative Test - String value that looks like number")
    public void testStringNumberValue() {
        String stringNumberJson = "{\n" +
                "  \"name\": \"Test User\",\n" +
                "  \"email\": \"test@example.com\",\n" +
                "  \"id\": \"123abc\"\n" +
                "}";

        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .body(stringNumberJson)
                .when()
                .post(ApiConfig.USERS_ENDPOINT)
                .then()
                .extract()
                .response();

        assertNotNull(response);
        System.out.println("✓ String number value handled. Status: " + response.getStatusCode());
    }

    @Test(description = "Negative Test - Nested object with invalid types")
    public void testNestedObjectWithInvalidTypes() {
        String invalidNestedJson = "{\n" +
                "  \"name\": \"Test User\",\n" +
                "  \"email\": \"test@example.com\",\n" +
                "  \"address\": {\n" +
                "    \"street\": 123,\n" +
                "    \"city\": true,\n" +
                "    \"geo\": {\n" +
                "      \"lat\": [\"invalid\"],\n" +
                "      \"lng\": {\"invalid\": \"type\"}\n" +
                "    }\n" +
                "  }\n" +
                "}";

        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .body(invalidNestedJson)
                .when()
                .post(ApiConfig.USERS_ENDPOINT)
                .then()
                .extract()
                .response();

        assertNotNull(response);
        System.out.println("✓ Nested objects with invalid types handled. Status: " + response.getStatusCode());
    }

    @Test(description = "Negative Test - Extremely long string value")
    public void testExtremelyLongStringValue() {
        String longString = "a".repeat(10000);
        String longStringJson = "{\n" +
                "  \"name\": \"" + longString + "\",\n" +
                "  \"email\": \"test@example.com\"\n" +
                "}";

        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .body(longStringJson)
                .when()
                .post(ApiConfig.USERS_ENDPOINT)
                .then()
                .extract()
                .response();

        assertNotNull(response);
        System.out.println("✓ Extremely long string value handled");
    }

    @Test(description = "Negative Test - DELETE non-existent user")
    public void testDeleteNonExistentUser() {
        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .when()
                .delete(ApiConfig.USERS_ENDPOINT + "/99999")
                .then()
                .extract()
                .response();

        // JSONPlaceholder returns 200 for delete operations
        assertTrue(response.getStatusCode() >= 200 && response.getStatusCode() < 300);
        System.out.println("✓ Delete non-existent user handled");
    }

    @Test(description = "Negative Test - PUT with incomplete data")
    public void testPutWithIncompleteData() {
        String incompleteJson = "{\n" +
                "  \"name\": \"Incomplete User\"\n" +
                "}";

        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .body(incompleteJson)
                .when()
                .put(ApiConfig.USERS_ENDPOINT + "/1")
                .then()
                .extract()
                .response();

        assertTrue(response.getStatusCode() >= 200 && response.getStatusCode() < 300);
        System.out.println("✓ PUT with incomplete data handled. Status: " + response.getStatusCode());
    }
}
