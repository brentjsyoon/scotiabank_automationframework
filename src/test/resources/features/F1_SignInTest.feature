# Author: Brent Yoon
# Date: Jan. 9, 2026
Feature: As a user I want to test the sign in page so that empty or invalid credentials cannot continue

  Background:
    Given User launches the application
    And All login fields should be displayed

  Scenario: User should not be able to sign in with invalid credentials
    When User enter invalid username and password
    And Click the sign in button
    Then User should be redirected to page saying "Sorry, we couldn't complete your request"

  Scenario Outline: User should not be able to sign in with empty sign in fields
    When User enter empty "<username>" and/or "<password>"
    And Click the sign in button
    Then the error message should be displayed

    Examples:
      | username  | password  |
      |           | test_pass |
      | test_user |           |
      |           |           |
