package tests;

import io.restassured.response.Response;
import org.testng.annotations.Test;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class ActivitiesCrudTest extends BaseTest {

    private final ObjectMapper mapper = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);

    @Test(priority = 1)
    public void createActivity() throws Exception {
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("id", 0);
        requestBody.put("title", "Learn API Testing");
        requestBody.put("dueDate", "2025-10-25T00:00:00");
        requestBody.put("completed", false);

        Response response = given()
                .spec(spec)
                .body(requestBody)
                .post("/Activities");

        response.then().statusCode(200);

        System.out.println("Sent:");
        System.out.println(mapper.writeValueAsString(requestBody));

        System.out.println("Response:");
        System.out.println(mapper.writeValueAsString(response.jsonPath().getMap("")));
    }

    @Test(priority = 2)
    public void readActivity() {
        int id = 1;

        Response response = given()
                .spec(spec)
                .get("/Activities/" + id);

        response.then().statusCode(200);

        System.out.println("Successfully read activity with ID: " + id);
        System.out.println("Response:");
        System.out.println(response.asPrettyString());
    }

    @Test(priority = 3)
    public void updateActivity() throws Exception {
        Map<String, Object> updatedBody = new HashMap<>();
        updatedBody.put("id", 0);
        updatedBody.put("title", "Learn REST API with Java");
        updatedBody.put("dueDate", "2025-10-30T00:00:00");
        updatedBody.put("completed", true);

        Response response = given()
                .spec(spec)
                .body(updatedBody)
                .put("/Activities/0");

        response.then().statusCode(200);

        System.out.println("Updated:");
        System.out.println(mapper.writeValueAsString(updatedBody));

        System.out.println("Response:");
        System.out.println(mapper.writeValueAsString(response.jsonPath().getMap("")));
    }

    @Test(priority = 4)
    public void deleteActivity() {
        int id = 0;

        Response response = given()
                .spec(spec)
                .delete("/Activities/" + id);

        response.then().statusCode(200);

        System.out.println("🗑️ Sent delete request for ID: " + id);
    }
}
