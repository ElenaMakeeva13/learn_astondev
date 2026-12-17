package org.example;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class RequestMethodsTest {

    @Test
    public void testGet() {
        RestAssured.baseURI = "https://postman-echo.com";

        given()
                .queryParam("foo1", "bar1")
                .queryParam("foo2", "bar2")
                .when()
                .get("/get")
                .then()
                .statusCode(200)
                .body("args.foo1", equalTo("bar1"))
                .body("args.foo2", equalTo("bar2"))
                .body("url", equalTo("https://postman-echo.com/get?foo1=bar1&foo2=bar2"))
                .body("headers.host", equalTo("postman-echo.com"));
    }

    @Test
    public void testPostForm() {
        RestAssured.baseURI = "https://httpbin.org";

        given()
                .contentType("application/x-www-form-urlencoded")
                .formParam("foo1", "Hello Aston")
                .formParam("foo2", "bar2")
                .when()
                .post("/post")
                .then()
                .statusCode(200)
                .body("form.foo1", equalTo("Hello Aston"))
                .body("form.foo2", equalTo("bar2"))
                .body("url", equalTo("https://httpbin.org/post"));
    }

    @Test
    public void testPostBody() {
        RestAssured.baseURI = "https://postman-echo.com";

        given()
                .contentType(ContentType.TEXT)
                .body("Hello Aston")
                .when()
                .post("/post")
                .then()
                .statusCode(200)
                .body("data", equalTo("Hello Aston"))
                .body("url", equalTo("https://postman-echo.com/post"));
    }

    @Test
    public void testPut() {
        RestAssured.baseURI = "https://postman-echo.com";

        given()
                .contentType(ContentType.TEXT)
                .body("Hello Aston")
                .when()
                .put("/put")
                .then()
                .statusCode(200)
                .body("data", equalTo("Hello Aston"))
                .body("url", equalTo("https://postman-echo.com/put"));
    }

    @Test
    public void testPatch() {
        RestAssured.baseURI = "https://postman-echo.com";

        given()
                .contentType(ContentType.TEXT)
                .body("Hello Aston")
                .when()
                .patch("/patch")
                .then()
                .statusCode(200)
                .body("data", equalTo("Hello Aston"))
                .body("url", equalTo("https://postman-echo.com/patch"));
    }

    @Test
    public void testDelete() {
        RestAssured.baseURI = "https://postman-echo.com";

        given()
                .queryParam("foo1", "bar1")
                .queryParam("foo2", "bar2")
                .when()
                .delete("/delete")
                .then()
                .statusCode(200)
                .body("args.foo1", equalTo("bar1"))
                .body("args.foo2", equalTo("bar2"))
                .body("url", equalTo("https://postman-echo.com/delete?foo1=bar1&foo2=bar2"));
    }
}