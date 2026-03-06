Feature: Hello World REST API
  As a user of the Hello World API
  I want to call the root endpoint
  So that I receive a greeting message

  Scenario: GET request to root endpoint returns Hello World
    Given the application is running
    When I send a GET request to "/"
    Then the response status code should be 200
    And the response body should be "Hello World!"

  Scenario: Response content type is plain text
    Given the application is running
    When I send a GET request to "/"
    Then the response content type should contain "text/plain"

  Scenario Outline: Multiple requests to root endpoint all succeed
    Given the application is running
    When I send a GET request to "/"
    Then the response status code should be <status>
    And the response body should be "<body>"

    Examples:
      | status | body         |
      | 200    | Hello World! |
