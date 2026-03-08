package api;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import utils.ConfigReader;

public class BaseApi {

    public RequestSpecification request() {
        return RestAssured.given()
                .baseUri(ConfigReader.getProperty("baseUrl"))
                .header("Content-Type", "application/json");
    }
}