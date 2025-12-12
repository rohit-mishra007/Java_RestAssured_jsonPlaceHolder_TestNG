package com.jsonplaceholder.utils;

import com.jsonplaceholder.pojo.*;

/**
 * Utility class for creating test data
 */
public class TestDataBuilder {
    
    /**
     * Build a valid User object with all fields populated
     */
    public static User buildValidUser(String name, String email, String username) {
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setUsername(username);
        user.setPhone("1-770-736-8031 x56442");
        user.setWebsite("hildegard.org");
        
        // Build Address
        Address address = new Address();
        address.setStreet("Kulas Light");
        address.setCity("Gwenborough");
        address.setZipcode("92998-3874");
        
        // Build Geo
        Geo geo = new Geo();
        geo.setLat("-37.3159");
        geo.setLng("81.1496");
        address.setGeo(geo);
        user.setAddress(address);
        
        // Build Company
        Company company = new Company();
        company.setName("Romaguera-Crona");
        company.setCatchPhrase("Multi-layered client-server neural-net");
        company.setBs("harness real-time e-markets");
        user.setCompany(company);
        
        return user;
    }

    /**
     * Build a User object with nested data for assertions
     */
    public static User buildUserWithNestedData() {
        User user = new User();
        user.setId(1);
        user.setName("Leanne Graham");
        user.setUsername("Bret");
        user.setEmail("Sincere@april.biz");
        user.setPhone("1-770-736-8031 x56442");
        user.setWebsite("hildegard.org");
        
        Address address = new Address();
        address.setStreet("Kulas Light");
        address.setSuite("Apt. 556");
        address.setCity("Gwenborough");
        address.setZipcode("92998-3874");
        
        Geo geo = new Geo();
        geo.setLat("-37.3159");
        geo.setLng("81.1496");
        address.setGeo(geo);
        user.setAddress(address);
        
        Company company = new Company();
        company.setName("Romaguera-Crona");
        company.setCatchPhrase("Multi-layered client-server neural-net");
        company.setBs("harness real-time e-markets");
        user.setCompany(company);
        
        return user;
    }

    /**
     * Build a User with special characters in name
     */
    public static User buildUserWithSpecialCharacters() {
        User user = new User();
        user.setName("User with Émojis 🚀 & Symbols @#$%");
        user.setEmail("special@characters.test");
        user.setUsername("special_user_123");
        user.setPhone("1-800-555-0123");
        user.setWebsite("special.org");
        
        Address address = new Address();
        address.setStreet("Kulas Light");
        address.setCity("Gwenborough");
        address.setZipcode("92998-3874");
        user.setAddress(address);
        
        Company company = new Company();
        company.setName("Test Company");
        user.setCompany(company);
        
        return user;
    }

    /**
     * Build a User with empty/null nested fields
     */
    public static User buildUserWithEmptyNestedFields() {
        User user = new User();
        user.setName("Empty Fields User");
        user.setEmail("empty@fields.test");
        user.setUsername("empty_user");
        
        Address address = new Address();
        address.setStreet("Test Street");
        address.setCity("Test City");
        address.setGeo(null); // Empty Geo
        user.setAddress(address);
        
        Company company = new Company();
        company.setName("");
        company.setCatchPhrase("");
        user.setCompany(company);
        
        return user;
    }

    /**
     * Build a User with invalid data types (for negative tests)
     */
    public static String buildUserWithInvalidDataTypes() {
        return "{" +
                "\"name\": \"Test User\"," +
                "\"email\": \"test@invalid.com\"," +
                "\"username\": \"testuser\"," +
                "\"id\": \"this-should-be-number\"," +
                "\"address\": {" +
                "\"street\": 123," +
                "\"city\": true" +
                "}" +
                "}";
    }

    /**
     * Build a Todo object
     */
    public static Todo buildTodo(Integer userId, String title, Boolean completed) {
        Todo todo = new Todo();
        todo.setUserId(userId);
        todo.setTitle(title);
        todo.setCompleted(completed);
        return todo;
    }
}
