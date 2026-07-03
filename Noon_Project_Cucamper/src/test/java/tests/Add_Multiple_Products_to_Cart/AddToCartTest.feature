Feature: Add Products to Cart

  Scenario: Search for a product and add three items to cart
    Given site is opened
    When search for product from json
    And get the names of the top three products
    And add three products to cart
    And go to cart page
    Then cart should contain 3 products
    And the added products should match the cart items

  Scenario: Increase quantity of the same product multiple times
    Given site is opened
    When search for product from json key "searchKeyword2"
    And click add to cart button 8 times for the first product
    And go to cart page
    Then the quantity of the product in cart should be 8


#  Scenario: Increase quantity of a product via Product Details Page
#    Given site is opened
#    When search for product from json key "searchKeyword2"
#    And open first product details page
#    And add product to cart from product details page
#    And continue shopping from product details page
#    And click increase quantity button 8 times on product details page
#    Then the quantity of the product on product details page should be 8