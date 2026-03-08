package api;

import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ClientApi extends BaseApi {

    public Response registerClient() {
        Map<String, Object> body = new HashMap<>();
        body.put("clientName", "Muhammad Bilal");
        body.put("clientEmail", "bilal" + UUID.randomUUID() + "@mail.com");

        return request()
                .body(body)
                .when()
                .post("/api-clients");
    }
}