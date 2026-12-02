package com.sailavanya.api.tests;

import com.sailavanya.api.base.BaseTest;
import com.sailavanya.api.models.Post;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

/**
 * CRUD coverage for the /posts resource, including POJO serialisation
 * on the way out and deserialisation on the way back.
 */
public class PostsApiTest extends BaseTest {

    @Test(description = "GET /posts/{id} deserialises into the Post model")
    public void getPostDeserialisesToPojo() {
        Post post =
                given()
                        .spec(requestSpec)
                        .pathParam("id", 1)
                .when()
                        .get("/posts/{id}")
                .then()
                        .spec(okSpec)
                        .statusCode(200)
                .extract()
                        .as(Post.class);

        assertThat(post.getId(), equalTo(1));
        assertThat(post.getUserId(), equalTo(1));
        assertThat(post.getTitle(), not(blankOrNullString()));
    }

    @Test(description = "POST /posts creates a resource and echoes the payload with a new id")
    public void createPostReturns201WithNewId() {
        Post newPost = new Post(1, "Automation in action", "Created by a REST Assured test.");

        Post created =
                given()
                        .spec(requestSpec)
                        .body(newPost)
                .when()
                        .post("/posts")
                .then()
                        .spec(okSpec)
                        .statusCode(201)
                .extract()
                        .as(Post.class);

        assertThat(created.getId(), equalTo(101));
        assertThat(created.getTitle(), equalTo(newPost.getTitle()));
        assertThat(created.getBody(), equalTo(newPost.getBody()));
    }

    @Test(description = "PUT /posts/{id} replaces the resource")
    public void updatePostReturnsUpdatedContent() {
        Post replacement = new Post(1, "Updated title", "Updated body.");

        given()
                .spec(requestSpec)
                .pathParam("id", 1)
                .body(replacement)
        .when()
                .put("/posts/{id}")
        .then()
                .spec(okSpec)
                .statusCode(200)
                .body("id", equalTo(1))
                .body("title", equalTo("Updated title"))
                .body("body", equalTo("Updated body."));
    }

    @Test(description = "DELETE /posts/{id} returns 200")
    public void deletePostReturns200() {
        given()
                .spec(requestSpec)
                .pathParam("id", 1)
        .when()
                .delete("/posts/{id}")
        .then()
                .statusCode(200);
    }

    @Test(description = "GET /posts?userId= returns only that user's posts")
    public void getPostsByUserReturnsOnlyThatUsersPosts() {
        given()
                .spec(requestSpec)
                .queryParam("userId", 1)
        .when()
                .get("/posts")
        .then()
                .spec(okSpec)
                .statusCode(200)
                .body("userId", everyItem(equalTo(1)))
                .body("$", hasSize(10));
    }
}
