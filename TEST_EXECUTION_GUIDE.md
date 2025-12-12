# Test Execution Guide

## Quick Start

### Prerequisites
- Java 11+
- Maven 3.6+
- Internet connection (for JSONPlaceholder API)

### Installation & Setup

1. **Clone and navigate to project**
   ```bash
   cd d:\Java_Project_Practice\Java_RestAssured_jsonPlaceHolder_TestNG
   ```

2. **Install Maven dependencies**
   ```bash
   mvn clean install
   ```

3. **Verify project structure**
   ```bash
   mvn validate
   ```

## Running Tests

### Run All Tests
```bash
mvn clean test
```

### Run Specific Test Suite

#### Positive Tests Only
```bash
mvn clean test -Dtest=UserPositiveTests
```

#### Negative Tests Only
```bash
mvn clean test -Dtest=UserNegativeTests
```

#### Edge Case Tests Only
```bash
mvn clean test -Dtest=UserEdgeCaseTests
```

### Run Specific Test Method
```bash
mvn clean test -Dtest=UserPositiveTests#testGetUserWithNestedAddressData
```

### Run Multiple Specific Tests
```bash
mvn clean test -Dtest=UserPositiveTests#testGetAllUsers,UserPositiveTests#testGetSingleUserJsonValid
```

### Run with Parallel Execution
```bash
mvn clean test -DsuiteXmlFile=src/test/resources/testng.xml
```

## Test Categories

### 1. Positive Tests (UserPositiveTests) - 14 Tests

Tests successful API operations and nested data validation:

| # | Test Name | Endpoint | Assertion |
|---|-----------|----------|-----------|
| 1 | testGetAllUsers | GET /users | Status 200, contains users |
| 2 | testGetSingleUserJsonValid | GET /users/1 | Valid JSON structure |
| 3 | testGetUserWithNestedAddressData | GET /users/1 | Address street == "Kulas Light" |
| 4 | testGetUserWithNestedGeoData | GET /users/1 | Geo lat == "-37.3159" |
| 5 | testGetUserWithNestedCompanyData | GET /users/1 | Company name == "Romaguera-Crona" |
| 6 | testGetUserById | GET /users/1 | User ID matches, basic fields correct |
| 7 | testGetNestedTodosForUser | GET /users/1/todos | Todos array populated |
| 8 | testGetTodosWithQueryParam | GET /todos?userId=1 | All todos have userId=1 |
| 9 | testCreateNewUser | POST /users | Status 201, user created |
| 10 | testUpdateUserWithPut | PUT /users/1 | Status 200, name updated |
| 11 | testUpdateUserWithPatch | PATCH /users/1 | Status 200, name patched |
| 12 | testDeleteUser | DELETE /users/1 | Status 200 |
| 13 | testMultipleUsersHaveValidNestedStructures | GET /users | All users have nested structures |
| 14 | testResponseTimeAcceptable | GET /users | Response time < 5000ms |

### 2. Negative Tests (UserNegativeTests) - 16 Tests

Tests error handling and invalid inputs:

| # | Test Name | Input | Expected |
|---|-----------|-------|----------|
| 1 | testGetNonExistentUserReturns404 | GET /users/99999 | Status 404 |
| 2 | testInvalidUserIdFormat | GET /users/invalid | Status 404 |
| 3 | testNegativeUserIdReturns404 | GET /users/-1 | Status 404 |
| 4 | testInvalidDataTypeBoolean | name: true | Handled |
| 5 | testInvalidDataTypeNumberForEmail | email: 12345 | Handled |
| 6 | testEmptyJsonObject | {} | Status 201 |
| 7 | testNullRequestBody | Empty string | Handled |
| 8 | testMalformedJson | Incomplete JSON | Handled |
| 9 | testInvalidQueryParameter | invalidParam=value | Status 200 |
| 10 | testVeryLargeUserId | GET /users/999999999999 | Status 404 |
| 11 | testSpecialCharactersInQueryParam | userId=@#$%^&*() | Handled |
| 12 | testArrayInsteadOfObject | Array JSON | Handled |
| 13 | testDuplicateFieldNames | Duplicate fields | Handled |
| 14 | testStringNumberValue | id: "123abc" | Handled |
| 15 | testNestedObjectWithInvalidTypes | Invalid nested types | Handled |
| 16 | testExtremelyLongStringValue | 10000 char string | Handled |

### 3. Edge Case Tests (UserEdgeCaseTests) - 20 Tests

Tests boundary conditions and unusual inputs:

| # | Test Name | Scenario | Assertion |
|---|-----------|----------|-----------|
| 1 | testCreateUserWithEmojisInName | Name with 🚀, 🎉 | Contains emoji |
| 2 | testCreateUserWithSpecialCharacters | @#$%^&*() in name | Contains symbols |
| 3 | testCreateUserWithUnicodeCharacters | Chinese, French, Russian text | UTF-8 encoding |
| 4 | testCreateUserWithEmptyGeoFields | Empty lat/lng strings | Handles empty values |
| 5 | testCreateUserWithNullAddress | address: null | Handled |
| 6 | testCreateUserWithEmptyStringFields | Empty name, email | Handled |
| 7 | testCreateUserWithVeryLongStrings | 500+ char strings | Handles long strings |
| 8 | testCreateUserWithWhitespaceInFields | Leading/trailing spaces | Preserves whitespace |
| 9 | testCreateUserWithHtmlScriptTags | `<script>alert('xss')</script>` | Stored as-is |
| 10 | testCreateUserWithSqlInjection | `'; DROP TABLE users; --` | Stored safely |
| 11 | testQueryWithZeroUserId | userId=0 | Empty results |
| 12 | testQueryWithNegativeUserId | userId=-1 | Handled |
| 13 | testQueryWithMultipleParameterValues | Multiple userId params | Both processed |
| 14 | testCreateUserWithNestedNullObjects | company: null | Handled |
| 15 | testCreateUserMissingRequiredFields | Only email provided | Handled |
| 16 | testUser1CompleteNestedStructure | Full verification | All fields validated |
| 17 | testCreateUserWithDecimalId | id: 123.456 | Handled |
| 18 | testCreateUserWithZeroPaddedId | id: "00123" | Handled |

## Expected Test Results

### Success Criteria
- ✓ All positive tests should PASS
- ✓ All negative tests should validate error handling
- ✓ All edge case tests should handle boundary conditions gracefully

### Sample Output
```
=============================================================
Test Started: UserPositiveTests.testGetAllUsers
Description: Verify API connectivity - Retrieve all users
=============================================================
✓ Successfully retrieved all users
✓ TEST PASSED: testGetAllUsers
  Duration: 145ms

=============================================================
Test Started: UserPositiveTests.testGetUserWithNestedAddressData
Description: Positive Test - Verify nested Address data
=============================================================
✓ Nested Address data verified: Kulas Light
✓ TEST PASSED: testGetUserWithNestedAddressData
  Duration: 89ms

...

# Test Suite Finished: JSONPlaceholder API Test Suite
# Total Tests: 50
# Passed: 50
# Failed: 0
# Skipped: 0
```

## Nested Data Examples

### User Object Retrieved from /users/1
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

### Test Assertions on Nested Data
```java
// Address assertions
assertEquals(user.getAddress().getStreet(), "Kulas Light");
assertEquals(user.getAddress().getCity(), "Gwenborough");

// Geo assertions
assertEquals(user.getAddress().getGeo().getLat(), "-37.3159");
assertEquals(user.getAddress().getGeo().getLng(), "81.1496");

// Company assertions
assertEquals(user.getCompany().getName(), "Romaguera-Crona");
```

## Troubleshooting

### Connection Issues
```
Error: java.net.ConnectException: Connection refused
Solution: Verify internet connection and API is accessible at https://jsonplaceholder.typicode.com
```

### JSON Parsing Errors
```
Error: JsonMappingException
Solution: Ensure POJO field names match API response exactly
```

### Lombok Not Working
```
Error: @Data annotation not recognized
Solution: Install Lombok plugin and enable annotation processing
```

### Maven Build Failures
```
Solution 1: mvn clean
Solution 2: mvn dependency:resolve
Solution 3: Rebuild project in IDE
```

## Performance Notes

- Average response time: 100-200ms per request
- Parallel execution runs 3 tests simultaneously
- Total execution time: ~2-3 minutes for all 50 tests

## Next Steps

1. Run all tests: `mvn clean test`
2. Review passing test output
3. Examine test code in each test class
4. Modify tests for your specific API endpoints
5. Add custom assertions as needed

## Test Data Used

All tests use real JSONPlaceholder API data:
- Base URL: https://jsonplaceholder.typicode.com
- User data: 10 predefined users (IDs 1-10)
- Todo data: 200 predefined todos
- All data is read-only and reset daily

## Important Notes

⚠️ **JSONPlaceholder Behavior**
- POST requests appear to succeed but don't persist
- IDs returned in POST requests are mock values
- All data resets daily
- Perfect for testing, not suitable for production data

✓ **Test Suite Designed For**
- Learning and practicing API testing
- Understanding RestAssured framework
- Testing TestNG functionality
- POJO design patterns with Lombok
