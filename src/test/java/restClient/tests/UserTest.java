package restClient.tests;

import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import restClient.specs.BaseSpec;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class UserTest {
    @Test
    @DisplayName("Получение пользователя по ID")
    public void getUserById () {
        String token = BaseSpec.getToken();

        String userId = "01MAF49202AEEHA438EQY28ZNX";
        Response response = given().log().all().header("Authorization", "Bearer " + token).spec(BaseSpec.requestSpecification).when().get("/users/" + userId);
        response.then().log().all().spec(BaseSpec.responseSpecification).body("email", equalTo("admin@practicesoftwaretesting.com"));
//запросы на создание и на добавление, удаление и тд
    }
}
