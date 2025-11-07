Feature: Sauce Demo Login Validation

  @UC-1
  Scenario Outline: UC-1 - Validate error message for empty credentials (Username is required)
    Given the user navigates to the Sauce Demo login page using "<browser>"
    And the user enters "<username>" and "<password>"
    When the user clears both username and password fields
    And the user attempts to login
    Then the error message should be "Epic sadface: Username is required"

    Examples:
      | browser | username      | password     |
      | Chrome  | standard_user | secret_sauce |
      | Firefox | problem_user  | secret_sauce |
      | Edge    | visual_user   | secret_sauce |

  @UC-2
  Scenario Outline: UC-2 - Validate error message for missing password (Password is required)
    Given the user navigates to the Sauce Demo login page using "<browser>"
    And the user enters "<username>" and "<password>"
    When the user clears the password field only
    And the user attempts to login
    Then the error message should be "Epic sadface: Password is required"

    Examples:
      | browser | username      | password     |
      | Chrome  | visual_user   | secret_sauce |
      | Firefox | problem_user  | secret_sauce |
      | Edge    | standard_user | secret_sauce |

  @UC-3
  Scenario Outline: UC-3 - Validate successful login
    Given the user navigates to the Sauce Demo login page using "<browser>"
    And the user enters "<username>" and "<password>"
    And the user attempts to login
    Then the app logo text should be "Swag Labs"

    Examples:
      | browser | username      | password     |
      | Chrome  | visual_user   | secret_sauce |
      | Firefox | problem_user  | secret_sauce |
      | Edge    | standard_user | secret_sauce |