package tests;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.http.ContentType;

public class BaseTest {
    protected RequestSpecification spec;

    public BaseTest() {
        spec = new RequestSpecBuilder()
                .setBaseUri("https://fakerestapi.azurewebsites.net/api/v1")
                .setContentType(ContentType.JSON)
                .build();
    }
}
