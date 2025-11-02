@EnterTripInformationInHomePage
Feature: Bus Booking Search

  Scenario Outline: User searches for available buses
    Given the user is on the KSRTC home page
    When the user selects "<fromCity>" as the departure city
    And the user selects "<toCity>" as the destination city
    And the user selects the travel date "<travelDate>"
    Then the user clicks on the search buses button
    Examples:
      | fromCity       | toCity    | travelDate  |
      | Chikkamagaluru | Bengaluru | 25-Nov-2025 |
