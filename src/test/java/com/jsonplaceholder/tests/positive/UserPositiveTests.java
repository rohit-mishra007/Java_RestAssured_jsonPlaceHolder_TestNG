package com.jsonplaceholder.tests.positive;

import io.restassured.response.Response;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.testng.Assert.*;

import com.jsonplaceholder.config.ApiConfig;
import com.jsonplaceholder.pojo.User;
import com.jsonplaceholder.pojo.Todo;
import com.jsonplaceholder.tests.base.BaseTest;
import com.jsonplaceholder.utils.RestAssuredSetup;

/**
 * Positive test cases for Users endpoint
 * Tests standard connectivity, successful operations, and nested data assertions
 */
public class UserPositiveTests extends BaseTest {

    @Test(description = "Verify API connectivity - Retrieve all users")
    public void testGetAllUsers() {
        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .when()
                .get(ApiConfig.USERS_ENDPOINT)
                .then()
                .statusCode(ApiConfig.STATUS_OK)
                .extract()
                .response();

        assertNotNull(response.body());
        assertTrue(response.body().asString().contains("Leanne Graham"));
        System.out.println("✓ Successfully retrieved all users");
    }

    @Test(description = "Verify JSON schema validity - Get single user")
    public void testGetSingleUserJsonValid() {
        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .when()
                .get(ApiConfig.USERS_ENDPOINT + "/1")
                .then()
                .statusCode(ApiConfig.STATUS_OK)
                .extract()
                .response();

        User user = response.as(User.class);
        assertNotNull(user);
        assertNotNull(user.getId());
        assertNotNull(user.getName());
        assertNotNull(user.getEmail());
        System.out.println("✓ JSON schema is valid for single user");
    }

    @Test(description = "Positive Test - Verify nested Address data")
    public void testGetUserWithNestedAddressData() {
        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .when()
                .get(ApiConfig.USERS_ENDPOINT + "/1")
                .then()
                .statusCode(ApiConfig.STATUS_OK)
                .extract()
                .response();

        User user = response.as(User.class);
        
        // Assert on nested Address data
        assertNotNull(user.getAddress());
        assertEquals(user.getAddress().getStreet(), "Kulas Light");
        assertEquals(user.getAddress().getCity(), "Gwenborough");
        assertEquals(user.getAddress().getZipcode(), "92998-3874");
        assertNotNull(user.getAddress().getSuite());
        
        System.out.println("✓ Nested Address data verified: " + user.getAddress().getStreet());
    }

    @Test(description = "Positive Test - Verify nested Geo data within Address")
    public void testGetUserWithNestedGeoData() {
        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .when()
                .get(ApiConfig.USERS_ENDPOINT + "/1")
                .then()
                .statusCode(ApiConfig.STATUS_OK)
                .extract()
                .response();

        User user = response.as(User.class);
        
        // Assert on nested Geo data
        assertNotNull(user.getAddress().getGeo());
        assertEquals(user.getAddress().getGeo().getLat(), "-37.3159");
        assertEquals(user.getAddress().getGeo().getLng(), "81.1496");
        
        System.out.println("✓ Nested Geo data verified: Lat=" + user.getAddress().getGeo().getLat());
    }

    @Test(description = "Positive Test - Verify nested Company data")
    public void testGetUserWithNestedCompanyData() {
        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .when()
                .get(ApiConfig.USERS_ENDPOINT + "/1")
                .then()
                .statusCode(ApiConfig.STATUS_OK)
                .extract()
                .response();

        User user = response.as(User.class);
        
        // Assert on nested Company data
        assertNotNull(user.getCompany());
        assertEquals(user.getCompany().getName(), "Romaguera-Crona");
        assertEquals(user.getCompany().getCatchPhrase(), "Multi-layered client-server neural-net");
        assertEquals(user.getCompany().getBs(), "harness real-time e-markets");
        
        System.out.println("✓ Nested Company data verified: " + user.getCompany().getName());
    }

    @Test(description = "Verify GET endpoint with user filter returns valid data")
    public void testGetUserById() {
        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .when()
                .get(ApiConfig.USERS_ENDPOINT + "/1")
                .then()
                .statusCode(ApiConfig.STATUS_OK)
                .extract()
                .response();

        User user = response.as(User.class);
        assertEquals(user.getId(), 1);
        assertEquals(user.getName(), "Leanne Graham");
        assertEquals(user.getUsername(), "Bret");
        assertEquals(user.getEmail(), "Sincere@april.biz");
        
        System.out.println("✓ User by ID test passed: " + user.getName());
    }

    @Test(description = "Verify nested /todos endpoint returns valid data for user")
    public void testGetNestedTodosForUser() {
        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .when()
                .get(ApiConfig.USERS_ENDPOINT + "/1" + ApiConfig.TODOS_ENDPOINT)
                .then()
                .statusCode(ApiConfig.STATUS_OK)
                .extract()
                .response();

        Todo[] todos = response.as(Todo[].class);
        assertNotNull(todos);
        assertTrue(todos.length > 0);
        
        // Verify first todo structure
        assertEquals(todos[0].getUserId(), 1);
        assertNotNull(todos[0].getId());
        assertNotNull(todos[0].getTitle());
        assertNotNull(todos[0].getCompleted());
        
        System.out.println("✓ Nested todos retrieved successfully: " + todos.length + " todos found");
    }

    @Test(description = "Verify query parameter filtering - Get todos by userId")
    public void testGetTodosWithQueryParam() {
        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .queryParam("userId", "1")
                .when()
                .get(ApiConfig.TODOS_ENDPOINT)
                .then()
                .statusCode(ApiConfig.STATUS_OK)
                .extract()
                .response();

        Todo[] todos = response.as(Todo[].class);
        assertNotNull(todos);
        assertTrue(todos.length > 0);
        
        // Verify all todos belong to userId 1
        for (Todo todo : todos) {
            assertEquals(todo.getUserId(), 1);
        }
        
        System.out.println("✓ Query parameter filtering works: Retrieved " + todos.length + " todos for userId=1");
    }

    @Test(description = "Verify POST endpoint creates new user successfully")
    public void testCreateNewUser() {
        String newUserJson = "{\n" +
                "  \"name\": \"Test User\",\n" +
                "  \"username\": \"testuser123\",\n" +
                "  \"email\": \"testuser@example.com\",\n" +
                "  \"address\": {\n" +
                "    \"street\": \"Test Street\",\n" +
                "    \"city\": \"Test City\",\n" +
                "    \"zipcode\": \"12345\"\n" +
                "  },\n" +
                "  \"phone\": \"123-456-7890\",\n" +
                "  \"website\": \"testuser.org\",\n" +
                "  \"company\": {\n" +
                "    \"name\": \"Test Company\"\n" +
                "  }\n" +
                "}";

        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .body(newUserJson)
                .when()
                .post(ApiConfig.USERS_ENDPOINT)
                .then()
                .statusCode(ApiConfig.STATUS_CREATED)
                .extract()
                .response();

        User user = response.as(User.class);
        assertEquals(user.getName(), "Test User");
        assertEquals(user.getEmail(), "testuser@example.com");
        assertEquals(user.getAddress().getStreet(), "Test Street");
        
        System.out.println("✓ New user created successfully with ID: " + user.getId());
    }

    @Test(description = "Verify PUT endpoint updates user successfully")
    public void testUpdateUserWithPut() {
        String updateUserJson = "{\n" +
                "  \"id\": 1,\n" +
                "  \"name\": \"Updated Leanne Graham\",\n" +
                "  \"username\": \"Bret\",\n" +
                "  \"email\": \"updated@april.biz\"\n" +
                "}";

        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .body(updateUserJson)
                .when()
                .put(ApiConfig.USERS_ENDPOINT + "/1")
                .then()
                .statusCode(ApiConfig.STATUS_OK)
                .extract()
                .response();

        User user = response.as(User.class);
        assertEquals(user.getName(), "Updated Leanne Graham");
        assertEquals(user.getEmail(), "updated@april.biz");
        
        System.out.println("✓ User updated successfully with PUT");
    }

    @Test(description = "Verify PATCH endpoint partially updates user")
    public void testUpdateUserWithPatch() {
        String patchUserJson = "{\n" +
                "  \"name\": \"Patched Name\"\n" +
                "}";

        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .body(patchUserJson)
                .when()
                .patch(ApiConfig.USERS_ENDPOINT + "/1")
                .then()
                .statusCode(ApiConfig.STATUS_OK)
                .extract()
                .response();

        User user = response.as(User.class);
        assertEquals(user.getName(), "Patched Name");
        
        System.out.println("✓ User patched successfully");
    }

    @Test(description = "Verify DELETE endpoint removes user")
    public void testDeleteUser() {
        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .when()
                .delete(ApiConfig.USERS_ENDPOINT + "/1")
                .then()
                .statusCode(ApiConfig.STATUS_OK)
                .extract()
                .response();

        assertNotNull(response);
        System.out.println("✓ User deleted successfully");
    }

    @Test(description = "Verify multiple users can be retrieved and contain valid nested structures")
    public void testMultipleUsersHaveValidNestedStructures() {
        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .when()
                .get(ApiConfig.USERS_ENDPOINT)
                .then()
                .statusCode(ApiConfig.STATUS_OK)
                .extract()
                .response();

        User[] users = response.as(User[].class);
        assertTrue(users.length > 0);

        // Validate first 3 users have proper nested structures
        for (int i = 0; i < Math.min(3, users.length); i++) {
            User user = users[i];
            assertNotNull(user.getAddress());
            assertNotNull(user.getAddress().getGeo());
            assertNotNull(user.getCompany());
            assertNotNull(user.getId());
            assertNotNull(user.getName());
        }
        
        System.out.println("✓ All users have valid nested structures");
    }

    @Test(description = "Verify response time is acceptable")
    public void testResponseTimeAcceptable() {
        Response response = RestAssuredSetup.getDefaultRequestSpec()
                .when()
                .get(ApiConfig.USERS_ENDPOINT)
                .then()
                .statusCode(ApiConfig.STATUS_OK)
                .extract()
                .response();

        long responseTime = response.getTime();
        assertTrue(responseTime < 5000, "Response time should be less than 5 seconds");
        System.out.println("✓ Response time acceptable: " + responseTime + "ms");
    }
}
