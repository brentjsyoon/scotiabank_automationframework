# Scotiabank Test Automation Framework

This project is an automated UI testing framework for the Scotiabank website
built using Selenium WebDriver, Cucumber (BDD), and Maven.

Author: Brent Yoon

## Technologies Used
- Java 21
- Maven
- Selenium WebDriver
- Cucumber
- JUnit 5

## Project Structure
src/test/java       - Step definitions, page objects, test runners  
src/test/resources  - Feature files and test data  
target/screenshots  - Screenshots captured during test execution  
target				- Reports including (html, json, and JUnit xml)

## Running the Tests

Right-click on the project directory and Run As > Maven test (And do not touch you mouse during test)

## Description

Feature 1: Sign In Page
- Incorrect username and password failed authentication
- Missing username
- Missing password
- Missing both username and password

Feature 2: Bank Location Application
- Testing valid location inputs
- Testing invalid location inputs
- Testing valid transit number input
- Testing invalid format of transit number

Feature 3: Home Page
- Testing scrolling down webpage
- Testing scrolling up webpage
- Testing navigation bar hover reveals dropdown functionality
- Testing language change to French of webpage