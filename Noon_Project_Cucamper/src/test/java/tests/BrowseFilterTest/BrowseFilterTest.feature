Feature: Browse and Filter Electronics

  Scenario: Filter electronics by price range and sort by rating
    Given site is opened
    When navigate to electronics page
    And apply price filter using saved data
    And sort by customer rating