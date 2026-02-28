import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import main.java.com.bexio.home.config.ConfigManager;

public class BaseTest {

    @BeforeSuit
    public void globalSetup() {
        RestAssured.baseUri = ConfigManager.getProperty("base.url");

        RestAssured.port = Integer.parseInt(ConfigManager.getProperty("base.port"));

        RestAssured.filters(new RequestLoggingFilter(), new ResponseLoggingFilter());
    }
    
}


