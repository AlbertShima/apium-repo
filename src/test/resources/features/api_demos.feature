Feature: Navigate the ApiDemos app
  As a tester
  I want to open different sections of the ApiDemos app
  So that I can check the menus work

  Background:
    Given the ApiDemos app is open

  Scenario: Open the Views section
    When I tap on "Views"
    Then I should see "Animation"

  Scenario: Open the Alert Dialogs screen
    When I tap on "App"
    And I tap on "Alert Dialogs"
    Then I should see "OK Cancel dialog with a message"

  Scenario Outline: Each main menu opens its sub-menu
    When I tap on "<menu>"
    Then I should see "<item>"

    Examples:
      | menu      | item           |
      | Animation | Bouncing Balls |
      | Graphics  | Arcs           |
      | Text      | LogTextBox     |
