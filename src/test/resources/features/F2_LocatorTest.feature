# Author: Brent Yoon
# Date: Jan. 9, 2026
Feature: As a user I want see bank locations information

  Background:
    Given User launches the location application

  Scenario Outline: User should be able to find bank locations based on city, address, or postal code
    When User selects location option
    And Enters "<location>"
    And Click enter key
    Then User should see the different bank locations

    Examples:
      | location                              |
      | Toronto                               |
      | 845 Sherbrooke St W, Montreal, Quebec |
      | M5V 3L9                               |

  Scenario: User should not get results if location is invalid
    When User selects location option
    And Enters invalid location
    And Click enter key
    Then User should not get any location results

  Scenario: User should be able to see bank locations based on transit number
    When User selects transit number option
    And Enters valid transit number
    Then User waits for location results

  Scenario Outline: User should see unable to retrieve message if transit number is invalid
    When User selects transit number option
    And Enters invalid "<transit number>"
    Then User waits for error message

    Examples:
      | transit number |
      | 1234           |
      | 123456         |
      | 00000          |
      | abcde          |
