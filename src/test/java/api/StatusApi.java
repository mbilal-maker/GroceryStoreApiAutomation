package api;

import io.restassured.response.Response;

public class StatusApi extends BaseApi {

    public Response getStatus() {
        return request()
                .when()
                .get("/status");
    }
}