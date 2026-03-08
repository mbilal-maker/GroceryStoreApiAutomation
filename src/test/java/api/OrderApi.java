package api;

import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

public class OrderApi extends BaseApi {

    public Response createOrder(String accessToken, String cartId) {
        Map<String, Object> body = new HashMap<>();
        body.put("cartId", cartId);
        body.put("customerName", "Muhammad Bilal");

        return request()
                .header("Authorization", "Bearer " + accessToken)
                .body(body)
                .when()
                .post("/orders");
    }

    public Response getAllOrders(String accessToken) {
        return request()
                .header("Authorization", "Bearer " + accessToken)
                .when()
                .get("/orders");
    }

    public Response getSingleOrder(String accessToken, String orderId) {
        return request()
                .header("Authorization", "Bearer " + accessToken)
                .pathParam("orderId", orderId)
                .when()
                .get("/orders/{orderId}");
    }

    public Response updateOrder(String accessToken, String orderId, String comment) {
        Map<String, Object> body = new HashMap<>();
        body.put("comment", comment);

        return request()
                .header("Authorization", "Bearer " + accessToken)
                .pathParam("orderId", orderId)
                .body(body)
                .when()
                .patch("/orders/{orderId}");
    }

    public Response deleteOrder(String accessToken, String orderId) {
        return request()
                .header("Authorization", "Bearer " + accessToken)
                .pathParam("orderId", orderId)
                .when()
                .delete("/orders/{orderId}");
    }
}