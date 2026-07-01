Feature: Add Product To Cart

  @smoke
  Scenario: Add Product To Cart

    Given the user is logged into the application
    When the user adds a product to the cart
    Then the product should be added successfully