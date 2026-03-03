# Author: Brent Yoon
# Date: Jan. 9, 2026
Feature: As a user I want see the various functionalities of the home page such as hovering over
navigation bar to reveal more options and scrolling of the page look correct

  Background:
    Given User launches the home page application

  Scenario: User should be able to scroll to the bottom of the webpage
    When User scrolls down to the bottom
    Then User should see footer element

  Scenario: User should be able to scroll up to the top of the webpage
    And User scrolls down to the bottom
    When User scrolls up to the top
    Then User should see header element

  Scenario Outline: User should see more options when hovering over the navigation bar
    When User hovers over each "<navigation element>"
    Then User should see options drop down of "<navigation element>"

    Examples:
      | navigation element      |
      | Bank Accounts           |
      | Credit Cards            |
      | Investments             |
      | Loans & Lines of Credit |
      | Mortgages               |
      | Insurance               |
      | Advice+                 |
      | Scene+                  |
      | Programs                |
      | Rates & Fees            |

  Scenario: User should be able to change the language to French when button is pressed
    When User selects French from language dropdown
    Then User should see "Services bancaires aux particuliers | Banque Scotia, Canada" as the title of the webpage
