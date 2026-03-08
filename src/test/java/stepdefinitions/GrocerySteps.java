package stepdefinitions;

import api.CartApi;
import api.ClientApi;
import api.OrderApi;
import api.ProductApi;
import api.StatusApi;
import context.ScenarioContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.List;
import java.util.Map;

public class GrocerySteps {

    StatusApi statusApi = new StatusApi();
    ProductApi productApi = new ProductApi();
    CartApi cartApi = new CartApi();
    ClientApi clientApi = new ClientApi();
    OrderApi orderApi = new OrderApi();

    @Given("the Grocery Store API is available")
    public void the_grocery_store_api_is_available() {
        Assert.assertTrue(true);
    }

    @When("the user sends a GET request to status endpoint")
    public void the_user_sends_a_get_request_to_status_endpoint() {
        ScenarioContext.response = statusApi.getStatus();
    }

    @When("the user sends a GET request to get all products")
    public void the_user_sends_a_get_request_to_get_all_products() {
        ScenarioContext.response = productApi.getAllProducts();
    }

    @Then("the products list should not be empty")
    public void the_products_list_should_not_be_empty() {
        List<Map<String, Object>> products = ScenarioContext.response.jsonPath().getList("$");
        Assert.assertNotNull(products);
        Assert.assertTrue(products.size() > 0, "Products list is empty");
    }

    @Then("the first product id should be stored")
    public void the_first_product_id_should_be_stored() {
        ScenarioContext.productId = ScenarioContext.response.jsonPath().getInt("[0].id");
        Assert.assertTrue(ScenarioContext.productId > 0, "Product id was not stored");
    }

    @When("the user sends a GET request to get single product")
    public void the_user_sends_a_get_request_to_get_single_product() {
        ScenarioContext.response = productApi.getSingleProduct(ScenarioContext.productId);
    }

    @When("the user creates a new cart")
    public void the_user_creates_a_new_cart() {
        ScenarioContext.response = cartApi.createCart();
        if (ScenarioContext.response.getStatusCode() == 201) {
            ScenarioContext.cartId = ScenarioContext.response.jsonPath().getString("cartId");
        }
    }

    @Then("the cart id should be generated")
    public void the_cart_id_should_be_generated() {
        Assert.assertNotNull(ScenarioContext.cartId);
        Assert.assertFalse(ScenarioContext.cartId.isEmpty());
    }

    @When("the user gets the created cart")
    public void the_user_gets_the_created_cart() {
        ScenarioContext.response = cartApi.getCart(ScenarioContext.cartId);
    }

    @When("the user adds product with id {int} to the cart")
    public void the_user_adds_product_with_id_to_the_cart(Integer productId) {
        ScenarioContext.response = cartApi.addItemToCart(ScenarioContext.cartId, productId);
        if (ScenarioContext.response.getStatusCode() == 201) {
            ScenarioContext.itemId = ScenarioContext.response.jsonPath().getString("itemId");
        }
    }

    @Then("the item id should be generated")
    public void the_item_id_should_be_generated() {
        Assert.assertNotNull(ScenarioContext.itemId);
        Assert.assertFalse(ScenarioContext.itemId.isEmpty());
    }

    @When("the user gets cart items")
    public void the_user_gets_cart_items() {
        ScenarioContext.response = cartApi.getCartItems(ScenarioContext.cartId);
    }

    @When("the user updates the item quantity to {int}")
    public void the_user_updates_the_item_quantity_to(Integer quantity) {
        ScenarioContext.response = cartApi.updateQuantity(
                ScenarioContext.cartId,
                ScenarioContext.itemId,
                quantity
        );
    }

    @When("the user replaces the cart item with product id {int} and quantity {int}")
    public void the_user_replaces_the_cart_item_with_product_id_and_quantity(Integer productId, Integer quantity) {
        ScenarioContext.response = cartApi.replaceProductInCart(
                ScenarioContext.cartId,
                ScenarioContext.itemId,
                productId,
                quantity
        );
    }

    @When("the user deletes the created cart item")
    public void the_user_deletes_the_created_cart_item() {
        ScenarioContext.response = cartApi.deleteItemFromCart(
                ScenarioContext.cartId,
                ScenarioContext.itemId
        );
    }

    @When("the user registers a new API client")
    public void the_user_registers_a_new_api_client() {
        ScenarioContext.response = clientApi.registerClient();
        if (ScenarioContext.response.getStatusCode() == 201) {
            ScenarioContext.accessToken = ScenarioContext.response.jsonPath().getString("accessToken");
        }
    }

    @Then("the access token should be generated")
    public void the_access_token_should_be_generated() {
        Assert.assertNotNull(ScenarioContext.accessToken);
        Assert.assertFalse(ScenarioContext.accessToken.isEmpty());
    }

    @Given("the user has a valid access token")
    public void the_user_has_a_valid_access_token() {
        ScenarioContext.response = clientApi.registerClient();
        ScenarioContext.accessToken = ScenarioContext.response.jsonPath().getString("accessToken");
        Assert.assertNotNull(ScenarioContext.accessToken);
    }

    @Given("the user has a cart with product id {int}")
    public void the_user_has_a_cart_with_product_id(Integer productId) {
        ScenarioContext.response = cartApi.createCart();
        ScenarioContext.cartId = ScenarioContext.response.jsonPath().getString("cartId");

        ScenarioContext.response = cartApi.addItemToCart(ScenarioContext.cartId, productId);
        ScenarioContext.itemId = ScenarioContext.response.jsonPath().getString("itemId");
    }

    @When("the user creates an order")
    public void the_user_creates_an_order() {
        ScenarioContext.response = orderApi.createOrder(
                ScenarioContext.accessToken,
                ScenarioContext.cartId
        );

        if (ScenarioContext.response.getStatusCode() == 201) {
            ScenarioContext.orderId = ScenarioContext.response.jsonPath().getString("orderId");
        }
    }

    @Then("the order id should be generated")
    public void the_order_id_should_be_generated() {
        Assert.assertNotNull(ScenarioContext.orderId);
        Assert.assertFalse(ScenarioContext.orderId.isEmpty());
    }

    @When("the user gets all orders")
    public void the_user_gets_all_orders() {
        ScenarioContext.response = orderApi.getAllOrders(ScenarioContext.accessToken);
    }

    @Given("the user has created an order")
    public void the_user_has_created_an_order() {
        ScenarioContext.response = cartApi.createCart();
        ScenarioContext.cartId = ScenarioContext.response.jsonPath().getString("cartId");

        ScenarioContext.response = cartApi.addItemToCart(ScenarioContext.cartId, 4646);
        ScenarioContext.itemId = ScenarioContext.response.jsonPath().getString("itemId");

        ScenarioContext.response = orderApi.createOrder(
                ScenarioContext.accessToken,
                ScenarioContext.cartId
        );
        ScenarioContext.orderId = ScenarioContext.response.jsonPath().getString("orderId");
    }

    @When("the user gets the created order")
    public void the_user_gets_the_created_order() {
        ScenarioContext.response = orderApi.getSingleOrder(
                ScenarioContext.accessToken,
                ScenarioContext.orderId
        );
    }

    @When("the user updates the created order with comment {string}")
    public void the_user_updates_the_created_order_with_comment(String comment) {
        ScenarioContext.response = orderApi.updateOrder(
                ScenarioContext.accessToken,
                ScenarioContext.orderId,
                comment
        );
    }

    @When("the user deletes the created order")
    public void the_user_deletes_the_created_order() {
        ScenarioContext.response = orderApi.deleteOrder(
                ScenarioContext.accessToken,
                ScenarioContext.orderId
        );
    }

    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be(Integer expectedStatusCode) {
        Assert.assertEquals(
                ScenarioContext.response.getStatusCode(),
                expectedStatusCode.intValue()
        );
    }
}