@parabank
Feature: Parabank Login

  Scenario Outline: Login validation
    Given I open the Parabank login page
    When I sign in with username "<username>" and password "<password>"
    Then I should be validated based on login result for username "<username>" and password "<password>"

  Examples:
    | username | password |
    | john     | demo     |
    | demo     | demo     |
