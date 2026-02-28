import main.java.com.bexio.home.core.ApiClient;
import main.java.com.bexio.home.utils.JsonDataReader;

public class UserApiTests extends BaseTest{
    
    @Test
    public void testCreateBook() {
        String payload = JsonDataReader.getJsonString("books/create_book_valid.json");

        given()
            .spec(ApiClient.getBaseSpec())
            .body(payload)
        .when()
            .post(Endpoints.CREATE_BOOK)
        .then()
            .statusCode(201)
            .body("status", equalTo("success"));
    }

    @Test
    public void getBookById() {
        given()
            .spec(ApiClient.getBaseSpec())
            .pathParam("id", 123)
        .when()
            .get(Endpoints.GET_BOOK_BY_ID)
        .then()
            .statusCode(200);
    }
}
