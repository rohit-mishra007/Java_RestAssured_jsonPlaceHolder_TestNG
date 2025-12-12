# JSONPlaceholder RestAssured TestNG Suite

## Project Overview

A comprehensive, production-ready test suite for the JSONPlaceholder API `/users` endpoint using **RestAssured** framework and **TestNG** test framework. All POJO classes are modeled using **Lombok** annotations for clean, maintainable code.

## Features

### ✅ POJO Classes with Lombok
- **User.java**: Main user entity with all fields
- **Address.java**: Nested address structure with geo coordinates
- **Geo.java**: Geolocation data (latitude/longitude)
- **Company.java**: Company information
- **Todo.java**: Todo items for nested endpoints

### ✅ Test Coverage

#### Positive Tests (UserPositiveTests)
- API connectivity and basic GET operations
- JSON schema validation
- Nested data assertions (Address, Geo, Company)
- Nested endpoint testing (/todos)
- Query parameter filtering
- POST (create), PUT (update), PATCH (partial update), DELETE operations
- Response time verification

#### Negative Tests (UserNegativeTests)
- 404 responses for non-existent resources
- Invalid data type handling
- Malformed JSON parsing
- Empty/null request bodies
- Special characters in query parameters
- Invalid query parameters
- Very large numeric values
- Array vs object type mismatches
- Duplicate field names

#### Edge Case Tests (UserEdgeCaseTests)
- Special characters and emojis in user names (🚀, 🎉)
- Unicode characters (Chinese, French, Russian)
- Empty nested fields (geo, company)
- Null nested objects
- Very long string values (500+ characters)
- Whitespace handling
- HTML/Script tag injection
- SQL injection attempt handling
- Zero and negative query parameters
- Missing required fields

## Project Structure

```
Java_RestAssured_jsonPlaceHolder_TestNG/
├── pom.xml
├── src/
│   └── test/
│       ├── java/
│       │   └── com/jsonplaceholder/
│       │       ├── config/
│       │       │   └── ApiConfig.java
│       │       ├── pojo/
│       │       │   ├── User.java
│       │       │   ├── Address.java
│       │       │   ├── Geo.java
│       │       │   ├── Company.java
│       │       │   └── Todo.java
│       │       ├── utils/
│       │       │   ├── RestAssuredSetup.java
│       │       │   ├── TestDataBuilder.java
│       │       │   └── ResponseValidator.java
│       │       └── tests/
│       │           ├── base/
│       │           │   └── BaseTest.java
│       │           ├── positive/
│       │           │   └── UserPositiveTests.java
│       │           ├── negative/
│       │           │   └── UserNegativeTests.java
│       │           └── edge/
│       │               └── UserEdgeCaseTests.java
│       └── resources/
│           └── testng.xml
└── README.md
```

## Dependencies

- **RestAssured 5.3.2**: HTTP client for API testing
- **TestNG 7.8.0**: Test framework
- **Lombok 1.18.30**: POJO annotation processor
- **Gson 2.10.1**: JSON parsing
- **Apache HttpComponents 4.5.14**: HTTP client utilities

## Setup Instructions

### Prerequisites
- Java 11 or higher
- Maven 3.6.0 or higher

### Installation

1. **Clone/Create the project:**
   ```bash
   cd d:\Java_Project_Practice\Java_RestAssured_jsonPlaceHolder_TestNG
   ```

2. **Install dependencies:**
   ```bash
   mvn clean install
   ```

3. **Configure IDE (if using Eclipse/IntelliJ):**
   - Install Lombok annotation processor plugin
   - Enable annotation processing in project settings

## Running Tests

### Run All Tests
```bash
mvn clean test
```

### Run Specific Test Class
```bash
mvn clean test -Dtest=UserPositiveTests
mvn clean test -Dtest=UserNegativeTests
mvn clean test -Dtest=UserEdgeCaseTests
```

### Run Specific Test Method
```bash
mvn clean test -Dtest=UserPositiveTests#testGetUserWithNestedAddressData
```

### Run With TestNG Suite
```bash
mvn clean test -DsuiteXmlFile=src/test/resources/testng.xml
```

## Test Details

### Endpoints Covered

1. **GET /users** - Retrieve all users
2. **GET /users/{id}** - Retrieve specific user
3. **GET /users/{id}/todos** - Retrieve nested todos for user
4. **GET /todos?userId={id}** - Filter todos by userId
5. **POST /users** - Create new user
6. **PUT /users/{id}** - Update complete user record
7. **PATCH /users/{id}** - Partially update user
8. **DELETE /users/{id}** - Delete user

### Key Test Scenarios

#### Positive Tests (14 tests)
1. API connectivity and list retrieval
2. JSON schema validation
3. Nested Address assertions: `assertEquals("Kulas Light", response.address.street)`
4. Nested Geo assertions: `assertEquals("-37.3159", response.address.geo.lat)`
5. Nested Company assertions: `assertEquals("Romaguera-Crona", response.company.name)`
6. Single user retrieval
7. Nested /todos endpoint
8. Query parameter filtering
9. POST request with nested objects
10. PUT request for full update
11. PATCH request for partial update
12. DELETE request
13. Multiple users validation
14. Response time verification

#### Negative Tests (16 tests)
1. 404 for non-existent resources
2. 404 for invalid user ID format
3. Boolean instead of string validation
4. Number instead of string for email
5. Empty JSON object handling
6. Null request body
7. Malformed JSON
8. Invalid query parameters
9. Very large user ID
10. Special characters in query params
11. Array instead of object
12. Duplicate field names
13. String that looks like number
14. Nested objects with invalid types
15. Extremely long strings (10000+ chars)
16. DELETE non-existent user

#### Edge Case Tests (20 tests)
1. **Emojis**: `🚀`, `🎉` in user names
2. **Special Characters**: `@#$%^&*()_+-={}[]|:;<>?,./`
3. **Unicode**: Chinese (用户), French (Utilisateur), Russian (Пользователь)
4. **Empty Geo Fields**: Empty lat/lng strings
5. **Null Nested Objects**: Null address, company
6. **Empty String Fields**: Empty name, email, etc.
7. **Very Long Strings**: 500+ character names
8. **Whitespace**: Leading/trailing spaces in fields
9. **HTML/Script Tags**: XSS attempt detection
10. **SQL Injection**: `'; DROP TABLE users; --`
11. **Zero UserId**: Query with userId=0
12. **Negative UserId**: Query with userId=-1
13. **Multiple Parameter Values**: Multiple userId params
14. **Null Company**: Missing company data
15. **Missing Required Fields**: Incomplete user objects
16. **Decimal ID**: Float value in numeric field
17. **Zero-Padded ID**: String with leading zeros

## Assertion Examples

### Nested Address Assertions
```java
assertEquals(user.getAddress().getStreet(), "Kulas Light");
assertEquals(user.getAddress().getCity(), "Gwenborough");
assertEquals(user.getAddress().getZipcode(), "92998-3874");
```

### Nested Geo Assertions
```java
assertEquals(user.getAddress().getGeo().getLat(), "-37.3159");
assertEquals(user.getAddress().getGeo().getLng(), "81.1496");
```

### Nested Company Assertions
```java
assertEquals(user.getCompany().getName(), "Romaguera-Crona");
assertEquals(user.getCompany().getCatchPhrase(), "Multi-layered client-server neural-net");
assertEquals(user.getCompany().getBs(), "harness real-time e-markets");
```

## Test Execution Output Example

```
✓ Successfully retrieved all users
✓ JSON schema is valid for single user
✓ Nested Address data verified: Kulas Light
✓ Nested Geo data verified: Lat=-37.3159
✓ Nested Company data verified: Romaguera-Crona
✓ User by ID test passed: Leanne Graham
✓ Nested todos retrieved successfully: 20 todos found
✓ Query parameter filtering works: Retrieved 20 todos for userId=1
✓ New user created successfully with ID: 101
✓ User updated successfully with PUT
✓ User patched successfully
✓ User deleted successfully
✓ All users have valid nested structures
✓ Response time acceptable: 150ms
```

## Configuration

### API Configuration (src/test/java/com/jsonplaceholder/config/ApiConfig.java)
```java
public static final String BASE_URL = "https://jsonplaceholder.typicode.com";
public static final String USERS_ENDPOINT = "/users";
public static final int STATUS_OK = 200;
public static final int STATUS_CREATED = 201;
```

### Modifying Configuration
Edit `ApiConfig.java` to:
- Change base URL for different API endpoints
- Modify timeout values
- Update expected status codes
- Adjust response codes

## Utility Classes

### RestAssuredSetup
Provides default request specifications with:
- Base URI configuration
- Content-Type headers
- Accept headers
- Request/response logging

### TestDataBuilder
Factory methods for creating test data:
- `buildValidUser()`: Complete valid user
- `buildUserWithNestedData()`: User with all nested structures
- `buildUserWithSpecialCharacters()`: User with emojis/symbols
- `buildUserWithEmptyNestedFields()`: User with null/empty nested data

### ResponseValidator
Validation helper methods:
- `validateStatusCode()`: Check HTTP status
- `validateFieldExists()`: Verify field presence
- `validateAddressData()`: Assert address data
- `validateGeoData()`: Assert geo data
- `validateCompanyData()`: Assert company data
- `validateResponseTime()`: Check response performance

## Extensibility

### Adding New Test Cases
1. Create new test method in appropriate test class
2. Use `RestAssuredSetup.getDefaultRequestSpec()` for requests
3. Use TestNG `@Test` annotation with description
4. Assert using TestNG `Assert` class

### Adding New POJO Classes
1. Create new class in `com.jsonplaceholder.pojo` package
2. Use Lombok annotations: `@Data`, `@NoArgsConstructor`, `@AllArgsConstructor`
3. Define fields matching API response structure

## Troubleshooting

### Issue: Lombok annotations not recognized
**Solution**: 
- Install Lombok plugin in IDE
- Enable annotation processing in project settings
- Rebuild project

### Issue: Tests connecting to wrong API
**Solution**: Verify `ApiConfig.BASE_URL` is set to correct endpoint

### Issue: JSON deserialization errors
**Solution**: Ensure POJO field names match API response JSON field names exactly

## Best Practices

1. **Test Isolation**: Each test is independent and can run in any order
2. **Meaningful Assertions**: Tests verify specific nested data values
3. **Clear Naming**: Test method names clearly describe what is being tested
4. **Data Builders**: Use TestDataBuilder for creating consistent test data
5. **Error Messages**: Assertions include descriptive failure messages
6. **Base Class**: Extend BaseTest for consistent setup/teardown

## CI/CD Integration

### GitHub Actions Example
```yaml
- name: Run Tests
  run: mvn clean test
```

### Jenkins Pipeline
```groovy
stage('Test') {
    steps {
        sh 'mvn clean test'
    }
}
```

## API Reference

### JSONPlaceholder API
- **Base URL**: https://jsonplaceholder.typicode.com
- **Documentation**: https://jsonplaceholder.typicode.com/

### User Object Structure
```json
{
  "id": 1,
  "name": "Leanne Graham",
  "username": "Bret",
  "email": "Sincere@april.biz",
  "address": {
    "street": "Kulas Light",
    "suite": "Apt. 556",
    "city": "Gwenborough",
    "zipcode": "92998-3874",
    "geo": {
      "lat": "-37.3159",
      "lng": "81.1496"
    }
  },
  "phone": "1-770-736-8031 x56442",
  "website": "hildegard.org",
  "company": {
    "name": "Romaguera-Crona",
    "catchPhrase": "Multi-layered client-server neural-net",
    "bs": "harness real-time e-markets"
  }
}
```

## License

This project is provided as-is for educational and testing purposes.

## Contact & Support

For issues or questions about the test suite, please review the test code and configuration files.
