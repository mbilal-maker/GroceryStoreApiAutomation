package api;

import io.restassured.response.Response;

public class ProductApi extends BaseApi {

    public Response getAllProducts() {
        return request()
                .queryParam("results", 20)
                .when()
                .get("/products");
    }

    public Response getSingleProduct(int productId) {
        return request()
                .pathParam("productId", productId)
                .when()
                .get("/products/{productId}");
    }
}