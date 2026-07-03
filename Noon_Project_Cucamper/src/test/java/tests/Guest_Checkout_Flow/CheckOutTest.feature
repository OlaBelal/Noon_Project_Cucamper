Feature: Verify Cart and Checkout

  Scenario Outline: Search for a product, verify cart price and discount, then checkout
    Given site is opened
    When search for "<keyword>"
    And add three products to cart
    And go to cart page
    Then total price should be greater than 0
    And shipping discount should be displayed
    When click checkout button

    Examples:
      | keyword     |
      | Headphones  |