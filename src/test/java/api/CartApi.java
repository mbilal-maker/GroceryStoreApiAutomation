package api;

import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

public class CartApi extends BaseApi {

    public Response createCart() {
        return request()
                .when()
                .post("/carts");
    }

    public Response getCart(String cartId) {
        return request()
                .pathParam("cartId", cartId)
                .when()
                .get("/carts/{cartId}");
    }

    public Response getCartItems(String cartId) {
        return request()
                .pathParam("cartId", cartId)
                .when()
                .get("/carts/{cartId}/items");
    }

    public Response addItemToCart(String cartId, int productId) {
        Map<String, Object> body = new HashMap<>();
        body.put("productId", productId);

        return request()
                .pathParam("cartId", cartId)
                .body(body)
                .when()
                .post("/carts/{cartId}/items");
    }

    public Response updateQuantity(String cartId, String itemId, int quantity) {
        Map<String, Object> body = new HashMap<>();
        body.put("quantity", quantity);

        return request()
                .pathParam("cartId", cartId)
                .pathParam("itemId", itemId)
                .body(body)
                .when()
                .patch("/carts/{cartId}/items/{itemId}");
    }

    public Response replaceProductInCart(String cartId, String itemId, int productId, int quantity) {
        Map<String, Object> body = new HashMap<>();
        body.put("productId", productId);
        body.put("quantity", quantity);

        return request()
                .pathParam("cartId", cartId)
                .pathParam("itemId", itemId)
                .body(body)
                .when()
                .put("/carts/{cartId}/items/{itemId}");
    }

    public Response deleteItemFromCart(String cartId, String itemId) {
        return request()
                .pathParam("cartId", cartId)
                .pathParam("itemId", itemId)
                .when()
                .delete("/carts/{cartId}/items/{itemId}");
    }
}