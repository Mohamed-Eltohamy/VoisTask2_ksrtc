@SelectSeatFlow
Feature: Seat Selection Page Flow

  Scenario Outline: Select bus, seat and continue to passenger details

    Given the user is on the KSRTC home page
    When the user selects "<fromCity>" as the departure city
    And the user selects "<toCity>" as the destination city
    And the user selects the travel date "<travelDate>"
    Then the user clicks on the search buses button
    And the user selects a bus to view seats
    And the user selects seat "<seatNumber>"
    And the user selects boarding point
    And the user selects dropping point
    And the user goes to passenger details page

    Examples:
      | fromCity       | toCity    | travelDate  | seatNumber |
      | Chikkamagaluru | Bengaluru | 25-Nov-2025 | 40         |