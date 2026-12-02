package com.sailavanya.api.tests;

import com.sailavanya.api.base.BaseTest;
import io.restassured.common.mapper.TypeRef;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

/**
 * Contract and content checks for the /users resource:
 * status codes, response shape, field-level validation and data extraction.
 */
public class UsersApiTest extends BaseTest {

    @Test(description = "GET /users returns the full user list with expected fields")
    public void getUsersReturnsListWithExpectedFields() {
        List<Map<String, Object>> users =
                given()
                        .spec(requestSpec)
                .when()
                        .get("/users")
                .then()
                        .spec(okSpec)
                        .statusCode(200)
                        .body("$", hasSize(10))
                        .body("[0]", hasKey("id"))
                        .body("[0]", hasKey("name"))
                        .body("[0]", hasKey("email"))
                        .body("[0].address", hasKey("city"))
                .extract()
                        .as(new TypeRef<List<Map<String, Object>>>() {});

        assertThat(users.get(0).get("name"), equalTo("Leanne Graham"));
        assertThat(users.get(0).get("email").toString(), containsString("@"));
    }

    @DataProvider(name = "userIds")
    public Object[][] userIds() {
        return new Object[][]{{1}, {2}, {5}, {10}};
    }

    @Test(dataProvider = "userIds", description = "GET /users/{id} returns the matching user")
    public void getUserByIdReturnsMatchingUser(int userId) {
        given()
                .spec(requestSpec)
                .pathParam("id", userId)
        .when()
                .get("/users/{id}")
        .then()
                .spec(okSpec)
                .statusCode(200)
                .body("id", equalTo(userId))
                .body("name", not(blankOrNullString()))
                .body("company.name", not(blankOrNullString()));
    }

    @Test(description = "GET /users/{id} with an unknown id returns 404")
    public void getUnknownUserReturns404() {
        given()
                .spec(requestSpec)
                .pathParam("id", 9999)
        .when()
                .get("/users/{id}")
        .then()
                .statusCode(404);
    }

    @Test(description = "GET /users?username= filters by query parameter")
    public void getUsersFilteredByUsername() {
        given()
                .spec(requestSpec)
                .queryParam("username", "Bret")
        .when()
                .get("/users")
        .then()
                .spec(okSpec)
                .statusCode(200)
                .body("$", hasSize(1))
                .body("[0].username", equalTo("Bret"));
    }
}
