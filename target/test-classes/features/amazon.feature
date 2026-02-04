Feature: Amazon basic functionality

  Scenario: Verify Amazon home page title
    Given user launches Amazon website
    Then page title should contain "Amazon"

  Scenario: Search for a product
    Given user launches Amazon website
    When user searches for "Laptop"
    Then search results should be displayed


