@Smoke
@Regression
@Sanity
Feature: Login Functionality

  Scenario Outline: Login with multiple users
    Given user launches the application
    And user navigate to loginpage
    When user logsin using "<usertype>"
    Then user should see proper login result for "<usertype>"

    Examples:
      | usertype    |
      | validUser   |
      | invalidUser |

  Scenario Outline: Login with multiple users
    Given user launches the application
    And user navigate to loginpage
    When user logsin using "<usertype>"
    Then user should see proper login result for "<usertype>"

    Examples:
      | usertype    |
      | validUser   |
      | invalidUser |