package restClient.specs;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.junit.jupiter.api.Test;
import serialize.BaseUrl;
import serialize.LoginTestRequest;

import static io.restassured.RestAssured.given;

public class BaseSpec {
    public static RequestSpecification requestSpecification = new RequestSpecBuilder().setBaseUri(BaseUrl.BASE_URL).setContentType(ContentType.JSON).build();
    public static ResponseSpecification responseSpecification = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
    public static ResponseSpecification responseLogin = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
    public static String getToken() {
        LoginTestRequest login = new LoginTestRequest("admin@practicesoftwaretesting.com", "welcome01");

        return given()
                .spec(requestSpecification)
                .body(login)
                .when()
                .post("/users/login")
                .then()
                .spec(responseLogin)
                .extract()
                .jsonPath()
                .getString("access_token");
    }
}
