package tests;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.platform.commons.logging.Logger;
import org.junit.platform.commons.logging.LoggerFactory;

import static io.restassured.RestAssured.*;
import static io.restassured.http.ContentType.JSON;
import static org.hamcrest.Matchers.*;

public class RestTests extends TestBase {
    private static final Logger log = LoggerFactory.getLogger(RestTests.class);

    @Test
    @DisplayName("Успешная аутентификация")
    void authUser() {
        String authData = "{\"email\": \"eve.holt@reqres.in\",\"password\": \"cityslicka\"}";

        given()
                .header("x-api-key", API_KEY)
                .body(authData)
                .contentType(JSON)
                .log().uri()

                .when()
                .post("/login")

                .then()
                .log().status()
                .log().body()
                .statusCode(200)
                .body("token", is("QpwL5tke4Pnpja7X4"));
    }

    @Test
    @DisplayName("Создание пользователя")
    void createUser() {
        String userData = "{\"name\": \"morpheus\",\"job\": \"leader\"}";

        given()
                .header("x-api-key", API_KEY)
                .body(userData)
                .contentType(JSON)
                .log().uri()

                .when()
                .post("/users")

                .then()
                .log().status()
                .log().body()
                .statusCode(201)
                .body("name", is("morpheus"))
                .body("job", is("leader"))
                .body("id", notNullValue())
                .body("createdAt", matchesPattern("^\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}\\.\\d{3}Z$"));
    }

    @Test
    @DisplayName("Получение пользователя")
    void getSingleUser() {
        given()
                .header("x-api-key", API_KEY)
                .contentType(ContentType.JSON)
                .log().uri()

                .when()
                .get("/users/2")

                .then()
                .log().status()
                .log().body()
                .statusCode(200)
                .body("data.id", is(2))
                .body("data.email", is("janet.weaver@reqres.in"))
                .body("data.first_name", is("Janet"))
                .body("data.last_name", is("Weaver"));
    }

    @Test
    @DisplayName("Получение пользователя")
    void deleteUser() {
        given()
                .header("x-api-key", API_KEY)
                .contentType(ContentType.JSON)
                .log().uri()

                .when()
                .delete("/users/2")

                .then()
                .log().status()
                .log().body()
                .statusCode(204);
    }

    @Test
    @DisplayName("Получение пользователя через Put")
    void updateUserViaPut() {
        String userData = "{\"name\": \"morpheus\",\"job\": \"zion resident\"}";

        given()
                .header("x-api-key", API_KEY)
                .body(userData)
                .contentType(JSON)
                .log().uri()

                .when()
                .put("/users/2")

                .then()
                .log().status()
                .log().body()
                .statusCode(200)
                .body("name", is("morpheus"))
                .body("job", is("zion resident"))
                .body("updatedAt", matchesPattern("^\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}\\.\\d{3}Z$"))
                .body("updatedAt", notNullValue());
    }

    @Test
    @DisplayName("Получение пользователя через Patch")
    void updateUserViaPatch() {
        String userData = "{\"name\": \"morpheus\",\"job\": \"zion resident\"}";

        given()
                .header("x-api-key", API_KEY)
                .body(userData)
                .contentType(JSON)
                .log().uri()

                .when()
                .patch("/users/2")

                .then()
                .log().status()
                .log().body()
                .statusCode(200)
                .body("name", is("morpheus"))
                .body("job", is("zion resident"))
                .body("updatedAt", matchesPattern("^\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}\\.\\d{3}Z$"))
                .body("updatedAt", notNullValue());
    }
}
