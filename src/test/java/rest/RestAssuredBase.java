package rest;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class RestAssuredBase {
    @Test
    public void sendPostRequest () {
        String json = """
                {
                  "id": 0,
                  "username": "Vasya1",
                  "firstName": "Vasilii",
                  "lastName": "Malcev",
                  "email": "adfadsf@dfsd.ru",
                  "password": "qwerty",
                  "phone": "89191835567",
                  "userStatus": 0
                }
                """;
        RestAssured.baseURI = "https://petstore.swagger.io/v2";
       given()
                .contentType(ContentType.JSON)
                .body(json)
                .when()
                .post("/user")
                .then().log()
                .all()
                .statusCode(200)
                .body("type",equalTo("unknown"))
                .body("code",Matchers.not(equalTo(201)))
                .body("message", Matchers.notNullValue());

            String json1 = """
            {
              "id": 0,
              "username": "Vasya1",
              "firstName": "Vasilii",
              "lastName": "Malcev",
              "email": "NEW_email@mail.ru",
              "password": "qwerty",
              "phone": "89191835567",
              "userStatus": 0
            }
            """;
            given()
                    .contentType(ContentType.JSON)
                    .pathParam("username", "Vasya1")
                    .body(json1)
                    .when()
                    .put("/user/{username}")
                    .then()
                    .statusCode(200)
                    .body("message", equalTo("Vasya1"));
        given()
                .pathParam("username", "Vasya1")
                .when()
                .delete("/user/{username}")
                .then()
                .statusCode(200)
                .body("message", equalTo("Vasya1"));
        /* given().pathParam("username","Petya")
                .log()
                .all()
                .when()
                .get("/user/{username}")
                .then()
                .log()
                .all()
                .statusCode(404);*/
    }
}
