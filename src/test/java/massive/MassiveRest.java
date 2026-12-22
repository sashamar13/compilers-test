package massive;

import io.restassured.RestAssured;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class MassiveRest {
    @Test
    public void sendGetRequest () {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
        given()
                .when()
                .get("/posts")
                .then()
                .log()
                .all()
                .statusCode(200)
                .body("[1].title",equalTo("qui est esse"))
                .body("size()", equalTo(100))
                .body("isEmpty()", equalTo(false))
        ;
    }
    @Test
    public void sendGet2 () {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
Post post =     given()
                .when()
                .get("/posts/1")
                .then()
                .log()
                .all()
                .statusCode(200)
                .extract()
                .as(Post.class);
        Assertions.assertEquals(1, post.id);
    }
}
