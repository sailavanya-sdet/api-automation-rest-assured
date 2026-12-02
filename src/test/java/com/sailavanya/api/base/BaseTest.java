package com.sailavanya.api.base;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.annotations.BeforeClass;

import static org.hamcrest.Matchers.lessThan;

/**
 * Shared test setup.
 *
 * Builds reusable request/response specifications once, so individual tests
 * state only what is specific to the scenario: endpoint, payload, assertions.
 * The target is JSONPlaceholder (https://jsonplaceholder.typicode.com), a
 * public fake REST API for testing. Override with -DbaseUrl=... to point the
 * same suite at another environment.
 */
public abstract class BaseTest {

    protected RequestSpecification requestSpec;
    protected ResponseSpecification okSpec;

    @BeforeClass(alwaysRun = true)
    public void setUpSpecs() {
        String baseUrl = System.getProperty("baseUrl", "https://jsonplaceholder.typicode.com");

        requestSpec = new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .log(LogDetail.URI)
                .build();

        okSpec = new ResponseSpecBuilder()
                .expectContentType(ContentType.JSON)
                .expectResponseTime(lessThan(5_000L))
                .build();
    }
}
