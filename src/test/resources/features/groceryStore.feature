Feature: Grocery Store API Automation

  Background:
    Given the Grocery Store API is available

  Scenario: Verify API status
    When the user sends a GET request to status endpoint
    Then the response status code should be 200

  Scenario: Get all products and single product
    When the user sends a GET request to get all products
    Then the response status code should be 200
    And the products list should not be empty
    And the first product id should be stored
    When the user sends a GET request to get single product
    Then the response status code should be 200

  Scenario: Create cart and get cart
    When the user creates a new cart
    Then the response status code should be 201
    And the cart id should be generated
    When the user gets the created cart
    Then the response status code should be 200

  Scenario: Add item to cart and get cart items
    When the user creates a new cart
    And the user adds product with id 4646 to the cart
    Then the response status code should be 201
    And the item id should be generated
    When the user gets cart items
    Then the response status code should be 200

  Scenario: Update quantity in cart
    When the user creates a new cart
    And the user adds product with id 4646 to the cart
    When the user updates the item quantity to 2
    Then the response status code should be 204

  Scenario: Replace product in cart
    When the user creates a new cart
    And the user adds product with id 4646 to the cart
    When the user replaces the cart item with product id 4643 and quantity 2
    Then the response status code should be 204

  Scenario: Delete item from cart
    When the user creates a new cart
    And the user adds product with id 4646 to the cart
    When the user deletes the created cart item
    Then the response status code should be 204

  Scenario: Register API client
    When the user registers a new API client
    Then the response status code should be 201
    And the access token should be generated

  Scenario: Create order
    Given the user has a valid access token
    And the user has a cart with product id 4646
    When the user creates an order
    Then the response status code should be 201
    And the order id should be generated

  Scenario: Get all orders
    Given the user has a valid access token
    When the user gets all orders
    Then the response status code should be 200

  Scenario: Get single order
    Given the user has a valid access token
    And the user has created an order
    When the user gets the created order
    Then the response status code should be 200

  Scenario: Update order
    Given the user has a valid access token
    And the user has created an order
    When the user updates the created order with comment "Pickup at 2 PM"
    Then the response status code should be 204

  Scenario: Delete order
    Given the user has a valid access token
    And the user has created an order
    When the user deletes the created order
    Then the response status code should be 204