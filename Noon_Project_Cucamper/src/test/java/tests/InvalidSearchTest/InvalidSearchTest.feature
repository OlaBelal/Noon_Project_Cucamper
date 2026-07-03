Feature: Invalid search validation

  Scenario: Search with an invalid keyword should return no results
    Given site is opened
    When search for invalid keyword
    Then no results message should be displayed
    And product count should be 0