import main.java.com.bexio.home.config.ConfigManager;

public class AuthenticationTests {
    
    @Test
    public void testAccessWithoutTokenIsDenied() {
        given()
            .baseUri(ConfigManager.getProperty("base.url"))
        .when()
            .get(Endpoints.GET_BOOK_BY_ID)
        .then()
            .statusCode(401); //Unauthorized
    }
}
