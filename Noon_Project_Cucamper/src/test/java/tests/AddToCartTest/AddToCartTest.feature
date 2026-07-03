Feature: Add Products to Cart

  Scenario: Search for a product and add three items to cart
    Given site is opened
    When search for product from json
    And get the names of the top three products
    And add three products to cart
    And go to cart page
    Then cart should contain 3 products
    And the added products should match the cart items