package serialize;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.ObjectMapper;
import io.restassured.response.Response;

import static io.restassured.RestAssured.get;
import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.*;

public class SerlializeUserTest {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    public void setUp0() {
        RestAssured.baseURI = BaseUrl.BASE_URL;
    }

    @Test
    public void testLoginAndDeserialize12() throws Exception {
        LoginTestRequest loginTestRequest = new LoginTestRequest("customer@practicesoftwaretesting.com", "welcome01");
       // String jsonRequest = objectMapper.writeValueAsString(loginTestRequest);
      //  System.out.println(jsonRequest);

        Response response = given()
                .contentType(ContentType.JSON)
                .body(loginTestRequest)
                .when()
                .post("/users/login")
                .then()
                .log().all()
                .statusCode(200)
                .extract().response();

        String jsonResponse = response.getBody().asString();
        LoginTestResponce loginTestResponce = objectMapper.readValue(jsonResponse, LoginTestResponce.class);

        System.out.println(loginTestResponce);

        assertEquals("bearer", loginTestResponce.getToken_type());
    }

    @Test
    public void testRegisterUser() throws Exception {
        RegisterTest newUser = new RegisterTest ("Ivan", "Ivanov", "9191783355", "1970-01-01", "HelloWsxedc123!!!", "email12397@mail.ru",
                new Address("Lenina", "5", "Piter", "State", "Country", "190095"));

       // String jsonRequest = objectMapper.writeValueAsString(newUser);
        //.out.println(jsonRequest);
        Response response = given()
                .spec(TestSpecification.sendPostRequest(newUser))
                .when()
                .post(BaseUrl.REGISTER_ENDPOINT)
                .then()
                .log().all()
                .statusCode(201)
                .extract().response();
        System.out.println("Ответ"  + response.getBody().asString());
    }
    @Test
    public void changePassword1() throws Exception {
        String email = "test_user_" + System.currentTimeMillis() + "@mail.ru";
        String oldPassword = "HelloWsxedc123!!!";
        RegisterTest newUser = new RegisterTest ("Ivan", "Ivanov", "9191783355", "1970-01-01", oldPassword, email,
                new Address("Lenina", "5", "Piter", "State", "Country", "190095"));


        Response response = given()
                .contentType(ContentType.JSON)
                .body(newUser)
                .when()
                .post("/users/register")
                .then()
                .spec(TestSpecification.assertResponseFromServer())
                .extract().response();
        System.out.println("Ответ"  + response.getBody().asString());

        LoginTestRequest loginTestRequest = new LoginTestRequest(email, oldPassword);
        Response loginResponse = given()
                .contentType(ContentType.JSON)
                .body(loginTestRequest)
                .when()
                .post("/users/login")
                .then()
                .extract().response();


        String jsonResponse = loginResponse.getBody().asString();
        LoginTestResponce loginTestResponce = objectMapper.readValue(jsonResponse, LoginTestResponce.class);
        String token = loginTestResponce.getAccess_token();
        ChangePassword newPass = new ChangePassword(oldPassword,"PivoVodka123!!!","PivoVodka123!!!");
        String debugJson = objectMapper.writeValueAsString(newPass);
        System.out.println("ОТПРАВЛЯЕМЫЙ JSON: " + debugJson);
        Response response1 = given()
                .header("Authorization", "Bearer " + token)
                .contentType(ContentType.JSON)
                .body(newPass)
                .when()
                .post("/users/change-password")
                .then()
                .log().all()
                .statusCode(200)
                .extract().response();
    }
    @Test

    public void updateUser1 () throws Exception {
        String email = "test_user_" + System.currentTimeMillis() + "@mail.ru";
        String oldPassword = "HelloWsxedc123!!!";
        RegisterTest newUser = new RegisterTest ("Ivan", "Ivanov", "9191783355", "1970-01-01", oldPassword, email,
                new Address("Lenina", "5", "Piter", "State", "Country", "190095"));
        Response response = given()
                .contentType(ContentType.JSON)
                .body(newUser)
                .when()
                .post("/users/register")
                .then()
                .log().all()
                .statusCode(201)
                .extract().response();
        Response response1 = given()
                .contentType(ContentType.JSON)
                .body(newUser)
                .when()
                .post("/users/register")
                .then()
                .log().all()
                .statusCode(201)
                .extract().response();
        System.out.println("Hello");
        System.out.println("Pivo");
        System.out.println("Vodka");
        System.out.println("Touareg");
        System.out.println("NewYear");
        System.out.println("Ответ"  + response.getBody().asString());
        String jsonResponse = response.getBody().asString();
        RegisterTestResponce registerTestResponce = objectMapper.readValue(jsonResponse, RegisterTestResponce.class);
        String id = registerTestResponce.getId();
        LoginTestRequest loginTestRequest = new LoginTestRequest(email, oldPassword);
        Response loginResponse = given()
                .contentType(ContentType.JSON)
                .body(loginTestRequest)
                .when()
                .post("/users/login")
                .then()
                .extract().response();


        String jsonResponseUpdateTest = loginResponse.getBody().asString();
        LoginTestResponce loginTestResponce = objectMapper.readValue(jsonResponseUpdateTest, LoginTestResponce.class);
        String token = loginTestResponce.getAccess_token();

        UpdateUserTest updateUser = new UpdateUserTest("Viktor", "Gromov", "9191783355", "1970-01-01", oldPassword, email,
                new Address("Lenina", "5", "Piter", "State", "Country", "190095"));
//        Response response1 = given()
//                .header("Authorization", "Bearer " + token)
//                .contentType(ContentType.JSON)
//                .body(updateUser)
//                .when()
//                .put("/users/"+id)
//                .then()
//                .log().all()
//                .statusCode(200)
//                .extract().response();

    }
}