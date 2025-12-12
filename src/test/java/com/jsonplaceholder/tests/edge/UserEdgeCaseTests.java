package com.jsonplaceholder.tests.edge;

import io.restassured.response.Response;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.testng.Assert.*;

import com.jsonplaceholder.config.ApiConfig;
import com.jsonplaceholder.pojo.User;
import com.jsonplaceholder.tests.base.BaseTest;
import com.jsonplaceholder.utils.RestAssuredSetup;
import com.google.gson.Gson;

/**
 * Edge case test scenarios
 * Tests special characters, empty fields, boundary conditions, and unusual inputs
 */
public class UserEdgeCaseTests extends BaseTest {

    @Test(description = "Edge Case - Create user with emojis in name")
    public void testCreateUserWithEmojisInName() {
        String userWithEmojis = "{\n" +
                "  \"name\": \"User 🚀 with Émojis 🎉 and Symbols\",\n" +
                "  \"username\": \"emoji_user\",\n" +
                "  \"email\": \"emoji@test.com\",\n" +
                "  \"phone\": \"123-456-7890\"\n" +
                "}";

        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .body(userWithEmojis)
                .when()
                .post(ApiConfig.USERS_ENDPOINT)
                .then()
                .statusCode(ApiConfig.STATUS_CREATED)
                .extract()
                .response();

        User user = response.as(User.class);
        assertNotNull(user);
        assertTrue(user.getName().contains("🚀"));
        System.out.println("✓ Emojis in user name handled correctly: " + user.getName());
    }

    @Test(description = "Edge Case - Create user with special characters and symbols")
    public void testCreateUserWithSpecialCharacters() {
        String userWithSpecialChars = "{\n" +
                "  \"name\": \"User @#$%^&*()_+-={}[]|:;<>?,./\",\n" +
                "  \"username\": \"special_user\",\n" +
                "  \"email\": \"special+user@test.com\",\n" +
                "  \"phone\": \"1-800-555-0123\"\n" +
                "}";

        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .body(userWithSpecialChars)
                .when()
                .post(ApiConfig.USERS_ENDPOINT)
                .then()
                .statusCode(ApiConfig.STATUS_CREATED)
                .extract()
                .response();

        User user = response.as(User.class);
        assertNotNull(user);
        assertTrue(user.getName().contains("@"));
        System.out.println("✓ Special characters in user name handled: " + user.getName());
    }

    @Test(description = "Edge Case - Create user with Unicode characters")
    public void testCreateUserWithUnicodeCharacters() {
        String userWithUnicode = "{\n" +
                "  \"name\": \"用户 Utilisateur Пользователь\",\n" +
                "  \"username\": \"unicode_user\",\n" +
                "  \"email\": \"unicode@test.com\"\n" +
                "}";

        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .body(userWithUnicode)
                .when()
                .post(ApiConfig.USERS_ENDPOINT)
                .then()
                .statusCode(ApiConfig.STATUS_CREATED)
                .extract()
                .response();

        User user = response.as(User.class);
        assertNotNull(user);
        assertNotNull(user.getName());
        System.out.println("✓ Unicode characters handled: " + user.getName());
    }

    @Test(description = "Edge Case - Create user with empty nested geo fields")
    public void testCreateUserWithEmptyGeoFields() {
        String userWithEmptyGeo = "{\n" +
                "  \"name\": \"User Empty Geo\",\n" +
                "  \"username\": \"empty_geo\",\n" +
                "  \"email\": \"empty_geo@test.com\",\n" +
                "  \"address\": {\n" +
                "    \"street\": \"Test Street\",\n" +
                "    \"city\": \"Test City\",\n" +
                "    \"geo\": {\n" +
                "      \"lat\": \"\",\n" +
                "      \"lng\": \"\"\n" +
                "    }\n" +
                "  }\n" +
                "}";

        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .body(userWithEmptyGeo)
                .when()
                .post(ApiConfig.USERS_ENDPOINT)
                .then()
                .statusCode(ApiConfig.STATUS_CREATED)
                .extract()
                .response();

        User user = response.as(User.class);
        assertNotNull(user);
        assertNotNull(user.getAddress());
        assertNotNull(user.getAddress().getGeo());
        assertEquals(user.getAddress().getGeo().getLat(), "");
        assertEquals(user.getAddress().getGeo().getLng(), "");
        System.out.println("✓ Empty geo fields handled correctly");
    }

    @Test(description = "Edge Case - Create user with null nested address")
    public void testCreateUserWithNullAddress() {
        String userWithNullAddress = "{\n" +
                "  \"name\": \"User Null Address\",\n" +
                "  \"username\": \"null_address\",\n" +
                "  \"email\": \"null_address@test.com\",\n" +
                "  \"address\": null\n" +
                "}";

        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .body(userWithNullAddress)
                .when()
                .post(ApiConfig.USERS_ENDPOINT)
                .then()
                .extract()
                .response();

        assertNotNull(response);
        System.out.println("✓ Null address handled. Status: " + response.getStatusCode());
    }

    @Test(description = "Edge Case - Create user with empty string fields")
    public void testCreateUserWithEmptyStringFields() {
        String userWithEmptyStrings = "{\n" +
                "  \"name\": \"\",\n" +
                "  \"username\": \"\",\n" +
                "  \"email\": \"\",\n" +
                "  \"phone\": \"\",\n" +
                "  \"website\": \"\"\n" +
                "}";

        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .body(userWithEmptyStrings)
                .when()
                .post(ApiConfig.USERS_ENDPOINT)
                .then()
                .statusCode(ApiConfig.STATUS_CREATED)
                .extract()
                .response();

        User user = response.as(User.class);
        assertNotNull(user);
        System.out.println("✓ Empty string fields handled");
    }

    @Test(description = "Edge Case - Create user with very long string values")
    public void testCreateUserWithVeryLongStrings() {
        String longName = "A".repeat(500);
        String longEmail = "test" + "a".repeat(200) + "@verylongemailaddress.com";
        
        String userWithLongStrings = "{\n" +
                "  \"name\": \"" + longName + "\",\n" +
                "  \"username\": \"longlongusername\",\n" +
                "  \"email\": \"" + longEmail + "\"\n" +
                "}";

        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .body(userWithLongStrings)
                .when()
                .post(ApiConfig.USERS_ENDPOINT)
                .then()
                .statusCode(ApiConfig.STATUS_CREATED)
                .extract()
                .response();

        User user = response.as(User.class);
        assertNotNull(user);
        assertTrue(user.getName().length() > 100);
        System.out.println("✓ Very long strings handled. Name length: " + user.getName().length());
    }

    @Test(description = "Edge Case - Create user with whitespace in fields")
    public void testCreateUserWithWhitespaceInFields() {
        String userWithWhitespace = "{\n" +
                "  \"name\": \"  User  With   Spaces  \",\n" +
                "  \"username\": \"  username_with_spaces  \",\n" +
                "  \"email\": \"  test@example.com  \"\n" +
                "}";

        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .body(userWithWhitespace)
                .when()
                .post(ApiConfig.USERS_ENDPOINT)
                .then()
                .statusCode(ApiConfig.STATUS_CREATED)
                .extract()
                .response();

        User user = response.as(User.class);
        assertNotNull(user);
        System.out.println("✓ Whitespace in fields handled: " + user.getName());
    }

    @Test(description = "Edge Case - Create user with HTML/Script tags in name")
    public void testCreateUserWithHtmlScriptTags() {
        String userWithHtmlTags = "{\n" +
                "  \"name\": \"<script>alert('xss')</script>\",\n" +
                "  \"username\": \"html_user\",\n" +
                "  \"email\": \"html@test.com\"\n" +
                "}";

        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .body(userWithHtmlTags)
                .when()
                .post(ApiConfig.USERS_ENDPOINT)
                .then()
                .statusCode(ApiConfig.STATUS_CREATED)
                .extract()
                .response();

        User user = response.as(User.class);
        assertNotNull(user);
        System.out.println("✓ HTML/Script tags in name stored as-is: " + user.getName());
    }

    @Test(description = "Edge Case - Create user with SQL injection attempt in name")
    public void testCreateUserWithSqlInjection() {
        String userWithSqlInjection = "{\n" +
                "  \"name\": \"'; DROP TABLE users; --\",\n" +
                "  \"username\": \"sql_user\",\n" +
                "  \"email\": \"sql@test.com\"\n" +
                "}";

        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .body(userWithSqlInjection)
                .when()
                .post(ApiConfig.USERS_ENDPOINT)
                .then()
                .statusCode(ApiConfig.STATUS_CREATED)
                .extract()
                .response();

        User user = response.as(User.class);
        assertNotNull(user);
        assertEquals(user.getName(), "'; DROP TABLE users; --");
        System.out.println("✓ SQL injection attempt stored safely");
    }

    @Test(description = "Edge Case - Query with zero as userId")
    public void testQueryWithZeroUserId() {
        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .queryParam("userId", "0")
                .when()
                .get(ApiConfig.TODOS_ENDPOINT)
                .then()
                .extract()
                .response();

        assertNotNull(response);
        // Should return empty array or no results
        System.out.println("✓ Query with userId=0 handled. Status: " + response.getStatusCode());
    }

    @Test(description = "Edge Case - Query with negative userId")
    public void testQueryWithNegativeUserId() {
        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .queryParam("userId", "-1")
                .when()
                .get(ApiConfig.TODOS_ENDPOINT)
                .then()
                .extract()
                .response();

        assertNotNull(response);
        System.out.println("✓ Query with negative userId handled. Status: " + response.getStatusCode());
    }

    @Test(description = "Edge Case - Query with multiple values for same parameter")
    public void testQueryWithMultipleParameterValues() {
        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .param("userId", "1")
                .param("userId", "2")
                .when()
                .get(ApiConfig.TODOS_ENDPOINT)
                .then()
                .extract()
                .response();

        assertNotNull(response);
        System.out.println("✓ Multiple parameter values handled");
    }

    @Test(description = "Edge Case - Create user with nested null objects")
    public void testCreateUserWithNestedNullObjects() {
        String userWithNullNested = "{\n" +
                "  \"name\": \"User Null Company\",\n" +
                "  \"username\": \"null_company\",\n" +
                "  \"email\": \"null@test.com\",\n" +
                "  \"company\": null\n" +
                "}";

        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .body(userWithNullNested)
                .when()
                .post(ApiConfig.USERS_ENDPOINT)
                .then()
                .statusCode(ApiConfig.STATUS_CREATED)
                .extract()
                .response();

        User user = response.as(User.class);
        assertNotNull(user);
        System.out.println("✓ Null company object handled");
    }

    @Test(description = "Edge Case - Create user with missing required fields")
    public void testCreateUserMissingRequiredFields() {
        String userMissingFields = "{\n" +
                "  \"email\": \"onlyemail@test.com\"\n" +
                "}";

        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .body(userMissingFields)
                .when()
                .post(ApiConfig.USERS_ENDPOINT)
                .then()
                .statusCode(ApiConfig.STATUS_CREATED)
                .extract()
                .response();

        User user = response.as(User.class);
        assertNotNull(user);
        System.out.println("✓ Missing required fields handled");
    }

    @Test(description = "Edge Case - Retrieve user 1 and verify all nested structures are present")
    public void testUser1CompleteNestedStructure() {
        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .when()
                .get(ApiConfig.USERS_ENDPOINT + "/1")
                .then()
                .statusCode(ApiConfig.STATUS_OK)
                .extract()
                .response();

        User user = response.as(User.class);
        
        // Assert all nested structures exist
        assertNotNull(user);
        assertNotNull(user.getId());
        assertNotNull(user.getName());
        assertNotNull(user.getAddress());
        assertNotNull(user.getAddress().getGeo());
        assertNotNull(user.getCompany());
        
        // Verify data integrity
        assertEquals(user.getId(), 1);
        assertEquals(user.getName(), "Leanne Graham");
        assertEquals(user.getAddress().getStreet(), "Kulas Light");
        assertEquals(user.getAddress().getCity(), "Gwenborough");
        assertEquals(user.getAddress().getGeo().getLat(), "-37.3159");
        assertEquals(user.getAddress().getGeo().getLng(), "81.1496");
        assertEquals(user.getCompany().getName(), "Romaguera-Crona");
        
        System.out.println("✓ Complete nested structure verified for user 1");
    }

    @Test(description = "Edge Case - Create user with decimal number in numeric field")
    public void testCreateUserWithDecimalId() {
        String userWithDecimal = "{\n" +
                "  \"id\": 123.456,\n" +
                "  \"name\": \"Decimal ID User\",\n" +
                "  \"username\": \"decimal_user\",\n" +
                "  \"email\": \"decimal@test.com\"\n" +
                "}";

        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .body(userWithDecimal)
                .when()
                .post(ApiConfig.USERS_ENDPOINT)
                .then()
                .statusCode(ApiConfig.STATUS_CREATED)
                .extract()
                .response();

        User user = response.as(User.class);
        assertNotNull(user);
        System.out.println("✓ Decimal in numeric field handled");
    }

    @Test(description = "Edge Case - Create user with zero-padded numeric ID")
    public void testCreateUserWithZeroPaddedId() {
        String userWithZeroPadded = "{\n" +
                "  \"id\": \"00123\",\n" +
                "  \"name\": \"Zero Padded User\",\n" +
                "  \"username\": \"padded_user\",\n" +
                "  \"email\": \"padded@test.com\"\n" +
                "}";

        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .body(userWithZeroPadded)
                .when()
                .post(ApiConfig.USERS_ENDPOINT)
                .then()
                .statusCode(ApiConfig.STATUS_CREATED)
                .extract()
                .response();

        assertNotNull(response);
        System.out.println("✓ Zero-padded numeric ID handled");
    }
}
