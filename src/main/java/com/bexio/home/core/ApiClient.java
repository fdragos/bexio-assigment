package main.java.com.bexio.home.core;

import io.restassured.builder.RequestSpecBuilder;
import main.java.com.bexio.home.config.ConfigManager;

public class ApiClient {
    public static RequestSpecification getBaseSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(ConfigManager.getProperty(base.url))
                .setContentType(ContentType.JSON)
                .addHeader("Authorization", ConfigManager.getProperty(admin.token))
                .build();
    }    
}
