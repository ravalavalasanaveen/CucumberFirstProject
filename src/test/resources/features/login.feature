Feature: Login functionality
 
  Scenario Outline: Successful login
    Given I open the browser and launch the login page
    When I login with username "<username>" and password "<password>"
    Then I should see the home page
    
  Examples: Successful login
    |username|password|
    |naveen12|admin   |
    |naveen1 |admin2  |
 
  Scenario Outline: Failed login
    Given I open the browser and launch the login page
    When I login with username "<username>" and password "<password>"
    Then I should see an error message "Login was unsuccessful"
    
  Examples: Failed login
    |username|password|
    |naveen28|admin   |
    |naveen18|admin2  |


