Feature: Browse and Filter Electronics

  Scenario: Filter electronics by price range and sort by rating
    Given site is opened
    When navigate to electronics page
    And apply price filter using saved data
    And sort by customer rating

  Scenario: Invalid price range - min greater than max
    Given site is opened
    When navigate to electronics page
    And apply invalid price filter from excel test case "InvalidRange"
    Then validation message should match expected result

  Scenario: Invalid price range - negative min value
    Given site is opened
    When navigate to electronics page
    And apply invalid price filter from excel test case "NegativeMin"
    Then validation message should match expected result

  Scenario: Invalid price range - negative max value
    Given site is opened
    When navigate to electronics page
    And apply invalid price filter from excel test case "NegativeMax"
    Then validation message should match expected result

  Scenario: Invalid price range - empty min field
    Given site is opened
    When navigate to electronics page
    And apply invalid price filter from excel test case "EmptyMin"
    Then validation message should match expected result

  Scenario: Invalid price range - empty max field
    Given site is opened
    When navigate to electronics page
    And apply invalid price filter from excel test case "EmptyMax"
    Then validation message should match expected result

