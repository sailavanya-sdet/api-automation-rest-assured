# API Automation — REST Assured (Java)

A REST API test automation project built with **REST Assured**, **TestNG** and **Maven**, demonstrating the patterns I use in production API testing: reusable request/response specifications, POJO (de)serialisation, data-driven tests, and contract-style assertions.

The suite runs against [JSONPlaceholder](https://jsonplaceholder.typicode.com), a public fake REST API.

## What's inside

| Area | Implementation |
| --- | --- |
| Reusable specs | `BaseTest` builds shared `RequestSpecification` / `ResponseSpecification` (base URI, content type, response-time budget) once per class |
| Models | Jackson-annotated POJOs (`models/Post`) serialised on requests and deserialised from responses |
| Data-driven tests | TestNG `@DataProvider` drives the same scenario across multiple user ids |
| Assertions | Status codes, JSON body shape and field-level checks, response extraction with `TypeRef`, negative (404) coverage |
| Configuration | Base URL overridable per environment with `-DbaseUrl=...` |
| CI | GitHub Actions workflow runs `mvn test` on every push / pull request and archives the Surefire reports |

## Test coverage

- **Users** — list shape and fields, get-by-id (data-driven), unknown-id 404, query-parameter filtering
- **Posts** — get + POJO deserialisation, create (201, payload echo, new id), full update (PUT), delete, filter by user

## Run it

```bash
mvn test                      # against JSONPlaceholder
mvn test -DbaseUrl=https://your-env.example.com
```

Requires JDK 17+ and Maven 3.8+.

## About

Built by **Sai Lavanya** — Lead SDET (12+ years) specialising in API automation, test automation framework architecture, and CI/CD-integrated quality gates.

- Portfolio: https://github.com/sailavanya-sdet
- LinkedIn: https://www.linkedin.com/in/sai-lavanya-262660246
