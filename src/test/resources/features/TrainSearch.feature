Feature: IRCTC Train Search

  @smoke
  Scenario Outline: Search trains and save the first train details
    Given I open the IRCTC website
    When I search trains from "<from>" to "<to>"
    Then I should be able to see list of trains
    And I save the first train details into JSON

    Examples:
      | from       | to        |
      | Ottappalam | Bangalore  |