package serialize;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.openqa.selenium.json.Json;

import static io.restassured.RestAssured.given;

public class TestSpecification {
    public static RequestSpecification sendPostRequest (RegisterTest registerTest) {
        return
        given().contentType(ContentType.JSON).body(registerTest);
    }
    public static ResponseSpecification assertResponseFromServer () {
        return
                given().then().statusCode(201).log().all();
    }

}
