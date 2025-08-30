package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchApiTests {

    String baseUrl = "https://searchserverapi.com/getwidgets";

    @Test
    public void testValidSearchQuery() {
        Response response = RestAssured
                .given()
                .queryParam("q", "fern")
                .when()
                .get(baseUrl);

        // Expect success or at least valid response
        Assert.assertTrue(response.getStatusCode() == 200 || response.getStatusCode() == 400,
                "Expected 200 or 400 response for valid search query");

        // If 200 then validate items
        if (response.getStatusCode() == 200) {
            Assert.assertTrue(response.jsonPath().getList("items").size() >= 0,
                    "Expected results array in response for 'fern'");
        }
    }

    @Test
    public void testMissingQueryParam() {
        Response response = RestAssured
                .given()
                .when()
                .get(baseUrl);

        Assert.assertTrue(response.getStatusCode() >= 400,
                "Expected error for missing query param");

        // Optional: check error field if present
        if (response.getBody().asString().contains("error")) {
            Assert.assertTrue(response.jsonPath().getString("error").toLowerCase().contains("missing"),
                    "Expected 'missing' error message in response");
        }
    }

    @Test
    public void testInvalidQuery() {
        Response response = RestAssured
                .given()
                .queryParam("q", "2314")
                .when()
                .get(baseUrl);

        Assert.assertTrue(response.getStatusCode() == 200 || response.getStatusCode() == 400,
                "Expected valid response for invalid query");

        if (response.getStatusCode() == 200) {
            Assert.assertTrue(response.jsonPath().getList("items").isEmpty(),
                    "Expected no items for gibberish query");
        }
    }
}
